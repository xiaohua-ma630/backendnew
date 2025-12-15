package com.chaoshan.service.food;

import com.chaoshan.entity.Food;
import com.chaoshan.mapper.food.FoodMapper;
import com.chaoshan.utils.FoodImageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodMapper foodMapper;

    @Override
    public HashMap<String, Object> getAllFoods() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            // 1. 查询数据库原始数据
            List<Food> foodList = foodMapper.selectAllFoods();
            // 2. 处理图片 URL（核心：与 HomeFood 保持一致）
            FoodImageUtils.handleFoodImgUrls(foodList);

            result.put("code", 200);
            result.put("message", "获取所有美食成功");
            result.put("data", foodList); // 返回处理后的数据
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取所有美食失败：" + e.getMessage());
            result.put("data", null);
        }
        return result;
    }

    @Override
    public List<Food> getHotFoods() {
        // 1. 查询热门美食
        List<Food> hotFoods = foodMapper.selectHotFoods();
        // 2. 处理图片 URL
        FoodImageUtils.handleFoodImgUrls(hotFoods);
        return hotFoods;
    }

    @Override
    public Food getFoodById(Long foodId) {
        if (foodId == null || foodId <= 0 || foodId > Integer.MAX_VALUE) {
            return null;
        }
        // 1. 按 ID 查询美食
        Food food = foodMapper.selectFoodById(foodId.intValue());
        // 2. 处理单个美食的图片 URL
        FoodImageUtils.handleSingleFoodImgUrl(food);
        return food;
    }
}