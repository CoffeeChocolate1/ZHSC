package com.sw.mapper;

import com.sw.domain.ProdPropValue;

public interface ProdPropValueMapper {
    int deleteByPrimaryKey(Long valueId);

    int insert(ProdPropValue record);

    int insertSelective(ProdPropValue record);

    ProdPropValue selectByPrimaryKey(Long valueId);

    int updateByPrimaryKeySelective(ProdPropValue record);

    int updateByPrimaryKey(ProdPropValue record);
}