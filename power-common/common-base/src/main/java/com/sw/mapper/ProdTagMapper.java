package com.sw.mapper;

import com.sw.domain.ProdTag;

public interface ProdTagMapper {
    int deleteByPrimaryKey(Long id);

    int insert(ProdTag record);

    int insertSelective(ProdTag record);

    ProdTag selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ProdTag record);

    int updateByPrimaryKey(ProdTag record);
}