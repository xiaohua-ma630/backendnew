package com.chaoshan.controller.food;

import com.chaoshan.entity.Food;
import com.chaoshan.service.food.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/food")
@CrossOrigin(origins = "*") // 允许跨域（前端可正常访问）
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/all")
    public HashMap<String, Object> getAllFoods() {
        return foodService.getAllFoods();
    }

    @GetMapping("/hot")
    public HashMap<String, Object> getHotFoods() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<Food> hotFoods = foodService.getHotFoods();
            result.put("code", 200);
            result.put("message", "获取热门美食成功");
            result.put("data", hotFoods);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取热门美食失败：" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/detail/{id}")
    public HashMap<String, Object> getFoodDetail(@PathVariable Long id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            Food food = foodService.getFoodById(id);
            if (food != null) {
                result.put("code", 200);
                result.put("message", "获取美食详情成功");
                result.put("data", food);
            } else {
                result.put("code", 404);
                result.put("message", "未找到该美食");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取美食详情失败：" + e.getMessage());
        }
        return result;
    }
}