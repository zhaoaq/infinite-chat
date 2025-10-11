package com.zhaoaq.infinitechat.authenticationservice.mapper;

import com.zhaoaq.infinitechat.authenticationservice.model.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author zhaoaq
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2025-09-10 16:18:53
* @Entity generator.domain.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




