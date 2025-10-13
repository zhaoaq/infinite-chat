package com.zhaoaq.infinitechat.offlinedatastoreservice.model;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @TableName message
 */
@TableName(value ="message")
@Data
public class Message implements Serializable {

    /**
     * 消息id
     */
    private Long messageId;

    /**
     * 回复消息的 id
     */
    private Long replyId;
    /**
     * 发送者id
     */
    private Long senderId;

    /**
     * 会话id
     */
    private Long sessionId;

    /**
     * 消息类型
     */
    private Integer type;

    /**
     * 消息内容
     */
    private String content;


    /**
     * 会话类型
     */
    private Integer sessionType;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 修改时间
     */
    private Date updatedAt;

    // 表示这些字段在数据库表中并不存在，是实体类中的逻辑字段
//    假设你查询一条消息记录，不仅要拿到消息本身的信息，还想同时拿到：
//    发送这条消息的用户信息（User 对象）
//    如果是红包消息，还想拿到红包详情（RedPacket 对象）
//    这样就不需要分别查询多次数据库，一次查询就能拿到完整的数据。
    @TableField(exist = false)
    private RedPacket redPacket;

    @TableField(exist = false)
    private User user;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}