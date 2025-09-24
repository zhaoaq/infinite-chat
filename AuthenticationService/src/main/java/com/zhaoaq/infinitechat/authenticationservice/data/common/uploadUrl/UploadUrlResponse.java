package com.zhaoaq.infinitechat.authenticationservice.data.common.uploadUrl;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @program: InfiniteChat
 * @class: UploadUrlResponse
 * @description: 上传资源请求接口响应体
 * @author: zhaoaq
 * @create: 2025-09-15 17:36
 **/
@Data
@Accessors(chain = true)
public class UploadUrlResponse {

    // 上传文件到的地址
    public String uploadUrl;
    // 下载文件通过的地址
    public String downloadUrl;
}
