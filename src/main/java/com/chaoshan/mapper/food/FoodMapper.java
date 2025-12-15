package com.chaoshan.mapper.food;

import com.chaoshan.entity.Food;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface FoodMapper {

    List<Food> selectHotFoods();

    List<Food> selectAllFoods();

    Food selectFoodById(Integer id);
}