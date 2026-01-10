package com.sw.mapper;

import com.sw.domain.Sku;

public interface SkuMapper {
    int deleteByPrimaryKey(Long skuId);

    int insert(Sku record);

    int insertSelective(Sku record);

    Sku selectByPrimaryKey(Long skuId);

    int updateByPrimaryKeySelective(Sku record);

    int updateByPrimaryKey(Sku record);
}