package mapper;

import com.sw.domain.ProdProp;

public interface ProdPropmapper {
    int deleteByPrimaryKey(Long propId);

    int insert(ProdProp record);

    int insertSelective(ProdProp record);

    ProdProp selectByPrimaryKey(Long propId);

    int updateByPrimaryKeySelective(ProdProp record);

    int updateByPrimaryKey(ProdProp record);
}