package com.chaoshan.service.home;

import com.chaoshan.entity.Attraction;
import com.chaoshan.entity.Food;
import com.chaoshan.entity.Souvenir; // 新增纪念品实体类引用
import com.chaoshan.mapper.home.HomeAttractionMapper;
import com.chaoshan.mapper.home.HomeFoodMapper;
import com.chaoshan.mapper.home.SouvenirMapper; // 新增纪念品Mapper引用
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class HomeServiceImpl implements HomeService {

    @Autowired
    private HomeFoodMapper homeFoodMapper;

    @Autowired
    private HomeAttractionMapper homeAttractionMapper;

    @Autowired
    private SouvenirMapper souvenirMapper; // 新增注入纪念品Mapper

    @Override
    public HashMap<String, Object> getHomeHotData() {
        // 1. 查询热门美食、景点、纪念品
        List<Food> hotFoods = homeFoodMapper.selectHotFoods();
        List<Attraction> hotAttractions = homeAttractionMapper.selectHotAttractions();
        List<Souvenir> hotSouvenirs = souvenirMapper.selectHotSouvenirs(); // 新增查询热门纪念品

        // 2. 处理图片URL：逗号分隔字符串 → 数组（核心改造）
        handleFoodImgUrls(hotFoods);    // 处理美食图片
        handleAttractionImgUrls(hotAttractions); // 处理景点图片
        handleSouvenirImgUrls(hotSouvenirs); // 处理纪念品图片

        // 3. 封装返回结果（新增热门纪念品）
        HashMap<String, Object> result = new HashMap<>();
        result.put("hotFoods", hotFoods);            // 热门美食列表
        result.put("hotAttractions", hotAttractions); // 热门景点列表
        result.put("hotSouvenirs", hotSouvenirs);    // 新增：热门纪念品列表
        result.put("code", 200);                     // 状态码：成功
        result.put("message", "获取热门数据成功");

        return result;
    }

    // 私有方法：处理美食图片URL（逗号分隔字符串转数组）
    private void handleFoodImgUrls(List<Food> hotFoods) {
        if (hotFoods == null || hotFoods.isEmpty()) {
            return;
        }
        hotFoods.forEach(food -> {
            // 数据库中photo字段是逗号分隔字符串，转为数组
            String photoStr = food.getPhoto();
            if (photoStr != null && !photoStr.isEmpty()) {
                food.setImgUrls(photoStr.split(",")); // 实体类需新增imgUrls数组字段
            } else {
                food.setImgUrls(new String[0]); // 空数组兜底
            }
        });
    }

    // 私有方法：处理景点图片URL（逗号分隔字符串转数组）
    private void handleAttractionImgUrls(List<Attraction> hotAttractions) {
        if (hotAttractions == null || hotAttractions.isEmpty()) {
            return;
        }
        hotAttractions.forEach(attraction -> {
            String photoStr = attraction.getPhoto();
            if (photoStr != null && !photoStr.isEmpty()) {
                attraction.setImgUrls(photoStr.split(",")); // 实体类需新增imgUrls数组字段
            } else {
                attraction.setImgUrls(new String[0]);
            }
        });
    }

    // 私有方法：处理纪念品图片URL（逗号分隔字符串转数组）
    private void handleSouvenirImgUrls(List<Souvenir> hotSouvenirs) {
        if (hotSouvenirs == null || hotSouvenirs.isEmpty()) {
            return;
        }
        hotSouvenirs.forEach(souvenir -> {
            String photoStr = souvenir.getPhoto();
            if (photoStr != null && !photoStr.isEmpty()) {
                souvenir.setImgUrls(photoStr.split(",")); // 实体类需新增imgUrls数组字段
            } else {
                souvenir.setImgUrls(new String[0]);
            }
        });
    }
}