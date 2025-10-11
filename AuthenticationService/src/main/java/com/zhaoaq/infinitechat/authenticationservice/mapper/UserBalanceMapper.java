package com.zhaoaq.infinitechat.authenticationservice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zhaoaq.infinitechat.authenticationservice.model.UserBalance;
import org.apache.ibatis.annotations.Mapper;

/**
 * @program: InfiniteChat
 * @class: UserBalanceMapper
 * @description: 用户余额表mapper接口
 * @author: zhaoaq
 * @create: 2025-10-04 03:45
 **/
@Mapper
public interface UserBalanceMapper extends BaseMapper<UserBalance> {
}
