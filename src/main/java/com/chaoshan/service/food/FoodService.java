package com.chaoshan.service.food;

import com.chaoshan.entity.Food;
import java.util.HashMap;
import java.util.List;

public interface FoodService {

    HashMap<String, Object> getAllFoods();

    List<Food> getHotFoods();

    Food getFoodById(Long foodId);
}