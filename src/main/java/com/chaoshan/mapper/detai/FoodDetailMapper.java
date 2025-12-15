package com.chaoshan.mapper.detai;

import com.chaoshan.entity.Food;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface FoodDetailMapper {
    // 根据ID查询美食详情
    Food selectFoodById(@Param("id") Integer id);
}