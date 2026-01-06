package mapper;

import com.sw.domain.Basket;

public interface Basketmapper {
    int deleteByPrimaryKey(Long basketId);

    int insert(Basket record);

    int insertSelective(Basket record);

    Basket selectByPrimaryKey(Long basketId);

    int updateByPrimaryKeySelective(Basket record);

    int updateByPrimaryKey(Basket record);
}