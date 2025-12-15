package com.chaoshan.mapper.detai;

import com.chaoshan.entity.SouvenirSell;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SouvenirSellMapper {
    List<SouvenirSell> selectBySouvenirId(@Param("souvenirId") Integer souvenirId);
    
    // 插入购买记录
    int insert(SouvenirSell souvenirSell);
}




