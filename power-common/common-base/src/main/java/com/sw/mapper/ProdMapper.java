package com.sw.mapper;

import com.sw.domain.Prod;

public interface ProdMapper {
    int deleteByPrimaryKey(Long prodId);

    int insert(Prod record);

    int insertSelective(Prod record);

    Prod selectByPrimaryKey(Long prodId);

    int updateByPrimaryKeySelective(Prod record);

    int updateByPrimaryKey(Prod record);
}