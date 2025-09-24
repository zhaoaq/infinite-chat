package com.zhaoaq.infinitechat.authenticationservice.data.user.updateAvatarRequest;

import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

/**
 * @program: InfiniteChat
 * @class: UpdateAvatarRequest
 * @description: 更新头像请求体
 * @author: zhaoaq
 * @create: 2025-09-17 18:52
 **/
@Data
@Accessors(chain = true)
public class UpdateAvatarRequest {
    @NotEmpty(message = "头像地址不能为空")
    private String avatarUrl;
}