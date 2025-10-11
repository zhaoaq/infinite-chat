package com.zhaoaq.infinitechat.messagingservice.model;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @program: InfiniteChat
 * @class: Friend
 * @description: 好友表
 * @author: zhaoaq
 * @create: 2025-09-29 02:13
 **/
@Data
@TableName("friend")
@Accessors(chain = true)
public class Friend {

    @TableId
    private Long id;

    private Long userId;

    private Long friendId;

    // 1: 好友, 2: 拉黑, 3: 删除
    private Integer status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}