package com.sw.mapper;

import com.sw.domain.ProdComm;

public interface ProdCommMapper {
    int deleteByPrimaryKey(Long prodCommId);

    int insert(ProdComm record);

    int insertSelective(ProdComm record);

    ProdComm selectByPrimaryKey(Long prodCommId);

    int updateByPrimaryKeySelective(ProdComm record);

    int updateByPrimaryKey(ProdComm record);
}