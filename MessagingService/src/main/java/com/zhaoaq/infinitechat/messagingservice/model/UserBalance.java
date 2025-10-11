package com.zhaoaq.infinitechat.messagingservice.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @program: InfiniteChat
 * @class: UserBalance
 * @description: 用户余额表
 * @author: zhaoaq
 * @create: 2025-10-02 14:08
 **/
@Data
@TableName("user_balance")
@Accessors(chain = true)
public class UserBalance {
    /**
     * 用户ID
     */
    @TableId("user_id")
    private Long userId;

    /**
     * 余额
     */
    @TableField("balance")
    private BigDecimal balance;

    /**
     * 更新时间
     */
    @TableField("updated_at")
    private LocalDateTime updatedAt;
}
