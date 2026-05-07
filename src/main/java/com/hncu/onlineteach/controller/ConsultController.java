package com.hncu.onlineteach.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RequestMapping("/ai")
@RequiredArgsConstructor
@RestController
@Tag(name = "ai咨询模块")
@Slf4j
public class ConsultController {

    private final ChatClient CourseServiceChatClient;

    @RequestMapping(value = "/consult",produces = "text/html;charset=utf-8")
    public Flux<String> chatStream(String prompt, String chatId) {
        return CourseServiceChatClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
                .stream()
                .content();

    }


//    @RequestMapping(value = "/consult",produces = "text/html;charset=utf-8")
//    public String chat(String prompt, String chatId ) {
//
//
//        String content = CourseServiceChatClient.prompt()
//                .user(prompt)
//                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, chatId))
//                .call()
//                .content();
//        return content;
//
//    }


}
