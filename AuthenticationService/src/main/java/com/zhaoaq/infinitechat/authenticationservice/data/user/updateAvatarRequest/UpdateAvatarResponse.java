package com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: UpdateAvatarResponse
 * @description: 更新头像响应体
 * @author: zhaoaq
 * @create: 2025-09-17 18:53
 **/
@Data
@Accessors(chain = true)
public class UpdateAvatarResponse {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 密码
     */
    private String password;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 手机号
     */
    private String phone;

    /**
     * 用户头像
     */
    private String avatar;

    /**
     * 个性签名
     */
    private String signature;

    /**
     * 性别 0 男 1 女 2 保密
     */
    private Integer gender;

    /**
     * 用户状态。1正常，2封禁，3注销
     */
    private Integer status;
}
