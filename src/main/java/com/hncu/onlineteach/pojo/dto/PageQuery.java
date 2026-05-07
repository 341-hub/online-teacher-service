package com.hncu.onlineteach.pojo.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.ai.tool.annotation.ToolParam;

import javax.validation.constraints.Min;

/**
 * <p>
 * 描述：分页查询父类对象
 * </p>

 */
@Getter
@Setter
@ToString
//@Builder
public class PageQuery {
    @Min(value = 1, message = "页码最小值为1")
    @Schema(description = "查询起始页面", example = "1",defaultValue = "1")
    @ToolParam(required = true, description = "页码")
    private long pageIndex=0;

    @Min(value = 1, message = "条数最小值为1")
    @Schema(description = "查询条数", example = "10",defaultValue = "10")
    @ToolParam(required = true, description = "分页大小")
    private long pageSize=10;
}
