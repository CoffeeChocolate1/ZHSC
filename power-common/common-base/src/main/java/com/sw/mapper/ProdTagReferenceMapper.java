package com.sw.mapper;

import com.sw.domain.ProdTagReference;

public interface ProdTagReferenceMapper {
    int deleteByPrimaryKey(Long referenceId);

    int insert(ProdTagReference record);

    int insertSelective(ProdTagReference record);

    ProdTagReference selectByPrimaryKey(Long referenceId);

    int updateByPrimaryKeySelective(ProdTagReference record);

    int updateByPrimaryKey(ProdTagReference record);
}