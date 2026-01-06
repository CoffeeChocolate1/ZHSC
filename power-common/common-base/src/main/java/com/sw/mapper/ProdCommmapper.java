package mapper;

import com.sw.domain.ProdComm;

public interface ProdCommmapper {
    int deleteByPrimaryKey(Long prodCommId);

    int insert(ProdComm record);

    int insertSelective(ProdComm record);

    ProdComm selectByPrimaryKey(Long prodCommId);

    int updateByPrimaryKeySelective(ProdComm record);

    int updateByPrimaryKey(ProdComm record);
}