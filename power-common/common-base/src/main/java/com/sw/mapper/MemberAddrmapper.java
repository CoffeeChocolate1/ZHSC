package mapper;

import com.sw.domain.MemberAddr;

public interface MemberAddrmapper {
    int deleteByPrimaryKey(Long addrId);

    int insert(MemberAddr record);

    int insertSelective(MemberAddr record);

    MemberAddr selectByPrimaryKey(Long addrId);

    int updateByPrimaryKeySelective(MemberAddr record);

    int updateByPrimaryKey(MemberAddr record);
}