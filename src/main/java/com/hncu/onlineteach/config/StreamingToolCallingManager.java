package com.hncu.onlineteach.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.ai.model.tool.*;
import org.springframework.ai.tool.definition.ToolDefinition;
import org.springframework.ai.tool.resolution.ToolCallbackResolver;
import org.springframework.util.Assert;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 自定义流式工具调用管理器，解决分块参数聚合问题。
 * 主要功能：将流式响应中可能分块传输的同一工具调用的参数片段进行合并，
 * 然后委托给内部的 DefaultToolCallingManager 执行实际调用。
 */
public class StreamingToolCallingManager implements ToolCallingManager {

    private static final Logger logger = LoggerFactory.getLogger(StreamingToolCallingManager.class);

    private final ToolCallingManager delegate;
    private final ToolCallbackResolver toolCallbackResolver;

    /**
     * 仅依赖 ToolCallbackResolver，内部创建 DefaultToolCallingManager
     */
    public StreamingToolCallingManager(ToolCallbackResolver toolCallbackResolver) {
        Assert.notNull(toolCallbackResolver, "toolCallbackResolver must not be null");
        this.toolCallbackResolver = toolCallbackResolver;
        this.delegate = DefaultToolCallingManager.builder()
                .toolCallbackResolver(toolCallbackResolver)
                .build();
    }

    @Override
    public List<ToolDefinition> resolveToolDefinitions(ToolCallingChatOptions chatOptions) {
        return delegate.resolveToolDefinitions(chatOptions);
    }

    @Override
    public ToolExecutionResult executeToolCalls(org.springframework.ai.chat.prompt.Prompt prompt, ChatResponse chatResponse) {
        // 1. 提取包含工具调用的 Generation
        Optional<Generation> optionalGen = chatResponse.getResults().stream()
                .filter(g -> !CollectionUtils.isEmpty(g.getOutput().getToolCalls()))
                .findFirst();

        if (optionalGen.isEmpty()) {
            logger.debug("No tool calls found in response, returning empty result.");
            // 修复：显式构建空结果，因为 ToolExecutionResult 没有 empty() 方法
            return ToolExecutionResult.builder()
                    .conversationHistory(Collections.emptyList())
                    .build();
        }

        Generation generation = optionalGen.get();
        AssistantMessage originalMessage = generation.getOutput();
        List<AssistantMessage.ToolCall> originalToolCalls = originalMessage.getToolCalls();

        // 2. 按工具调用 ID 聚合参数
        Map<String, List<AssistantMessage.ToolCall>> callsById = originalToolCalls.stream()
                .filter(tc -> tc.id() != null && !tc.id().isBlank())
                .collect(Collectors.groupingBy(AssistantMessage.ToolCall::id));

        List<AssistantMessage.ToolCall> aggregatedCalls = new ArrayList<>();
        for (Map.Entry<String, List<AssistantMessage.ToolCall>> entry : callsById.entrySet()) {
            List<AssistantMessage.ToolCall> calls = entry.getValue();
            if (calls.isEmpty()) continue;

            AssistantMessage.ToolCall first = calls.get(0);
            String mergedArguments = calls.stream()
                    .map(tc -> tc.arguments() != null ? tc.arguments() : "")
                    .collect(Collectors.joining());

            AssistantMessage.ToolCall aggregated = new AssistantMessage.ToolCall(
                    first.id(),
                    first.type(),
                    first.name(),
                    mergedArguments
            );
            aggregatedCalls.add(aggregated);

            logger.debug("Aggregated tool call [{}] from {} chunks, arguments length: {}",
                    first.name(), calls.size(), mergedArguments.length());
        }

        // 3. 如果没有有效的工具调用（例如所有调用都缺少 ID），返回空结果
        if (aggregatedCalls.isEmpty()) {
            logger.warn("All tool calls were invalid (missing ID), skipping execution.");
            return ToolExecutionResult.builder()
                    .conversationHistory(Collections.emptyList())
                    .build();
        }

        // 4. 构建新的 AssistantMessage（注意 content 可能为 null，转为空字符串）
        AssistantMessage consolidatedMessage = AssistantMessage.builder()
                .content(originalMessage.getText() != null ? originalMessage.getText() : "")
                .properties(originalMessage.getMetadata())
                .toolCalls(aggregatedCalls)
                .media(originalMessage.getMedia())
                .build();

        // 5. 构建新的 ChatResponse（只包含聚合后的 Generation）
        ChatResponse consolidatedResponse = ChatResponse.builder()
                .generations(List.of(new Generation(consolidatedMessage, generation.getMetadata())))
                .metadata(chatResponse.getMetadata())
                .build();

        // 6. 委托给内部的 DefaultToolCallingManager 执行
        return delegate.executeToolCalls(prompt, consolidatedResponse);
    }
}