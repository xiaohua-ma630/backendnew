package com.chaoshan.controller.detail;

import com.chaoshan.entity.AttractionRecommend;
import com.chaoshan.entity.FoodRecommend;
import com.chaoshan.entity.SouvenirSell;
import com.chaoshan.mapper.detai.AttractionRecommendMapper;
import com.chaoshan.mapper.detai.FoodRecommendMapper;
import com.chaoshan.mapper.detai.SouvenirSellMapper;
import com.chaoshan.service.detail.DetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/detail")
public class DetailController {

    @Autowired
    private DetailService detailService;
    @Autowired
    private FoodRecommendMapper foodRecommendMapper;
    @Autowired
    private AttractionRecommendMapper attractionRecommendMapper;
    @Autowired
    private SouvenirSellMapper souvenirSellMapper;

    // 景点详情（包含推荐记录）
    @GetMapping("/attraction/{id}")
    public HashMap<String, Object> getAttractionDetail(@PathVariable Integer id) {
        return detailService.getAttractionDetail(id);
    }

    // 美食详情（包含推荐记录）
    @GetMapping("/food/{id}")
    public HashMap<String, Object> getFoodDetail(@PathVariable Integer id) {
        return detailService.getFoodDetail(id);
    }

    // 单独获取美食推荐记录（解决前端404）
    @GetMapping("/food/{id}/recommendations")
    public HashMap<String, Object> getFoodRecommendations(@PathVariable Integer id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            System.out.println("查询美食ID：" + id);
            List<FoodRecommend> recommends = foodRecommendMapper.selectByFoodId(id);
            System.out.println("查询到推荐记录数：" + (recommends != null ? recommends.size() : 0));

            List<Map<String, Object>> recommendList = new ArrayList<>();
            if (recommends != null) {
                for (FoodRecommend recommend : recommends) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", recommend.getId());
                    map.put("reason", recommend.getReason());
                    map.put("userId", recommend.getUserId());
                    map.put("createTime", recommend.getCreateTime());
                    map.put("address", recommend.getAddress());
                    map.put("photo", recommend.getPhoto());
                    map.put("nearArea", recommend.getNearArea());

                    // 处理推荐图片URL
                    String photo = recommend.getPhoto();
                    if (photo != null && !photo.isEmpty()) {
                        map.put("photoUrls", photo.split(","));
                    } else {
                        map.put("photoUrls", new String[0]);
                    }
                    recommendList.add(map);
                }
            }

            result.put("code", 200);
            result.put("data", recommendList);
            result.put("message", "获取推荐记录成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取推荐记录失败：" + e.getMessage());
            e.printStackTrace();
        }
        return result;
    }

    // 单独获取景点推荐记录
    @GetMapping("/attraction/{id}/recommendations")
    public HashMap<String, Object> getAttractionRecommendations(@PathVariable Integer id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<AttractionRecommend> recommends = attractionRecommendMapper.selectByAttractionId(id);

            List<Map<String, Object>> recommendList = new ArrayList<>();
            if (recommends != null) {
                for (AttractionRecommend recommend : recommends) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", recommend.getId());
                    map.put("reason", recommend.getReason());
                    map.put("userId", recommend.getUserId());
                    map.put("createTime", recommend.getCreateTime());
                    map.put("address", recommend.getAddress());
                    map.put("photo", recommend.getPhoto());
                    map.put("nearArea", recommend.getNearArea());

                    // 处理推荐图片URL
                    String photo = recommend.getPhoto();
                    if (photo != null && !photo.isEmpty()) {
                        map.put("photoUrls", photo.split(","));
                    } else {
                        map.put("photoUrls", new String[0]);
                    }
                    recommendList.add(map);
                }
            }

            result.put("code", 200);
            result.put("data", recommendList);
            result.put("message", "获取推荐记录成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取推荐记录失败：" + e.getMessage());
        }
        return result;
    }

    // 周边详情（包含购买记录）
    @GetMapping("/souvenir/{id}")
    public HashMap<String, Object> getSouvenirDetail(@PathVariable Integer id) {
        return detailService.getSouvenirDetail(id);
    }

    // 单独获取周边购买记录（买家秀）
    @GetMapping("/souvenir/{id}/sells")
    public HashMap<String, Object> getSouvenirSells(@PathVariable Integer id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<SouvenirSell> sells = souvenirSellMapper.selectBySouvenirId(id);

            List<Map<String, Object>> sellList = new ArrayList<>();
            if (sells != null) {
                for (SouvenirSell sell : sells) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", sell.getId());
                    map.put("evaluate", sell.getEvaluate());
                    map.put("userId", sell.getUserId());
                    // 注意：使用 getter 方法获取 buyTime，不是字段直接访问
                    map.put("buyTime", sell.getBuyTime());
                    map.put("address", sell.getAddress());
                    map.put("photo", sell.getPhoto());
                    map.put("isCheck", sell.getIsCheck());

                    // 处理买家秀图片URL
                    String photo = sell.getPhoto();
                    if (photo != null && !photo.isEmpty()) {
                        String[] photos = photo.split(",");
                        // 处理图片路径
                        for (int i = 0; i < photos.length; i++) {
                            if (photos[i].startsWith("file:/")) {
                                String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                                photos[i] = "/img/" + fileName;
                            } else if (!photos[i].startsWith("http") && !photos[i].startsWith("/")) {
                                photos[i] = "/img/" + photos[i];
                            }
                        }
                        map.put("photoUrls", photos);
                    } else {
                        map.put("photoUrls", new String[0]);
                    }
                    sellList.add(map);
                }
            }

            result.put("code", 200);
            result.put("data", sellList);
            result.put("message", "获取购买记录成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取购买记录失败：" + e.getMessage());
        }
        return result;
    }
}