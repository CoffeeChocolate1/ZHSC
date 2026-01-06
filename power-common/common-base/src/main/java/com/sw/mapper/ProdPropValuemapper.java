package mapper;

import com.sw.domain.ProdPropValue;

public interface ProdPropValuemapper {
    int deleteByPrimaryKey(Long valueId);

    int insert(ProdPropValue record);

    int insertSelective(ProdPropValue record);

    ProdPropValue selectByPrimaryKey(Long valueId);

    int updateByPrimaryKeySelective(ProdPropValue record);

    int updateByPrimaryKey(ProdPropValue record);
}