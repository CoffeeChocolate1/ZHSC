package mapper;

import com.sw.domain.MemberCollection;

public interface MemberCollectionmapper {
    int deleteByPrimaryKey(Long id);

    int insert(MemberCollection record);

    int insertSelective(MemberCollection record);

    MemberCollection selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(MemberCollection record);

    int updateByPrimaryKey(MemberCollection record);
}