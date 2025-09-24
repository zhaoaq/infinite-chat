package com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl;

import lombok.Data;
import lombok.experimental.Accessors;
import javax.validation.constraints.NotEmpty;


/**
 * @program: InfiniteChat
 * @class: UploadUrlRequest
 * @description: 上传资源接口请求体
 * @author: zhaoaq
 * @create: 2025-09-15 17:36
 **/
@Data
@Accessors(chain = true)
public class UploadUrlRequest {
    @NotEmpty(message = "文件名不能为空")
    private String fileName;
}
