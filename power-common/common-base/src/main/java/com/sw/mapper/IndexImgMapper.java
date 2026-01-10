package com.sw.mapper;

import com.sw.domain.IndexImg;

public interface IndexImgMapper {
    int deleteByPrimaryKey(Long imgId);

    int insert(IndexImg record);

    int insertSelective(IndexImg record);

    IndexImg selectByPrimaryKey(Long imgId);

    int updateByPrimaryKeySelective(IndexImg record);

    int updateByPrimaryKey(IndexImg record);
}