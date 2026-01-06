package mapper;

import com.sw.domain.ProdTag;

public interface ProdTagmapper {
    int deleteByPrimaryKey(Long id);

    int insert(ProdTag record);

    int insertSelective(ProdTag record);

    ProdTag selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(ProdTag record);

    int updateByPrimaryKey(ProdTag record);
}