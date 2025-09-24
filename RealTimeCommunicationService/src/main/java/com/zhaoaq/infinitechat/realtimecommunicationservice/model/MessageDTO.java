package com.zhaoaq.infinitechat.realtimecommunicationservice.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: MessageDTO
 * @description: 消息实体类
 * @author: zhaoaq
 * @create: 2025-09-22 17:28
 **/
@Data
@Accessors(chain = true)
@JsonPropertyOrder({"type", "data"}) // json属性顺序
@JsonInclude(JsonInclude.Include.NON_NULL) // json中忽略null字段
public class MessageDTO {
    private Integer type;

    private Object data;
}
