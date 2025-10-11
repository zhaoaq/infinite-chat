package com.zhaoaq.infinitechat.messagingservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhaoaq.infinitechat.messagingservice.model.Message;
import org.apache.ibatis.annotations.Mapper;

/**
 * @program: InfiniteChat
 * @class: MessageMapper.xml
 * @description:
 * @author: zhaoaq
 * @create: 2025-09-29 02:16
 **/
@Mapper
public interface MessageMapper extends BaseMapper<Message> {
}
