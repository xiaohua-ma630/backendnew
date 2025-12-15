package com.chaoshan.mapper.home;

import com.chaoshan.entity.Souvenir;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SouvenirMapper {

    List<Souvenir> selectHotSouvenirs();

    List<Souvenir> selectAllSouvenirs();

    Souvenir selectSouvenirById(@Param("id") Integer id);
    
    // 更新库存和销量
    int updateStockAndSellCount(@Param("id") Integer id, @Param("quantity") Integer quantity);
}