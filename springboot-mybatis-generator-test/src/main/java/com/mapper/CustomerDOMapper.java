package com.mapper;

import com.pojo.CustomerDO;

public interface CustomerDOMapper {
    int insert(CustomerDO record);

    int insertSelective(CustomerDO record);
}