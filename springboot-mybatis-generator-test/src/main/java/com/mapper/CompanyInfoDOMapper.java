package com.mapper;

import com.pojo.CompanyInfoDOWithBLOBs;

public interface CompanyInfoDOMapper {
    int insert(CompanyInfoDOWithBLOBs record);

    int insertSelective(CompanyInfoDOWithBLOBs record);
}