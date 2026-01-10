package com.sw.mapper;

import com.sw.domain.MemberAddr;

public interface MemberAddrMapper {
    int deleteByPrimaryKey(Long addrId);

    int insert(MemberAddr record);

    int insertSelective(MemberAddr record);

    MemberAddr selectByPrimaryKey(Long addrId);

    int updateByPrimaryKeySelective(MemberAddr record);

    int updateByPrimaryKey(MemberAddr record);
}