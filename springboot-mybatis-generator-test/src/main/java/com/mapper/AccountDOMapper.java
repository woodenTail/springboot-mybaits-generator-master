package com.mapper;

import com.pojo.AccountDO;

public interface AccountDOMapper {
    int insert(AccountDO record);

    int insertSelective(AccountDO record);
}