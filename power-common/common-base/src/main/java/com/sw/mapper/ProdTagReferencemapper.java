package mapper;

import com.sw.domain.ProdTagReference;

public interface ProdTagReferencemapper {
    int deleteByPrimaryKey(Long referenceId);

    int insert(ProdTagReference record);

    int insertSelective(ProdTagReference record);

    ProdTagReference selectByPrimaryKey(Long referenceId);

    int updateByPrimaryKeySelective(ProdTagReference record);

    int updateByPrimaryKey(ProdTagReference record);
}