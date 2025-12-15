package com.chaoshan.service.detail;

import com.chaoshan.entity.Attraction;
import com.chaoshan.entity.AttractionRecommend;
import com.chaoshan.entity.Food;
import com.chaoshan.entity.FoodRecommend;
import com.chaoshan.entity.Souvenir;
import com.chaoshan.entity.SouvenirSell;
import com.chaoshan.mapper.detai.AttractionDetailMapper;
import com.chaoshan.mapper.detai.AttractionRecommendMapper;
import com.chaoshan.mapper.detai.FoodDetailMapper;
import com.chaoshan.mapper.detai.FoodRecommendMapper;
import com.chaoshan.mapper.detai.SouvenirDetailMapper;
import com.chaoshan.mapper.detai.SouvenirSellMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DetailServiceImpl implements DetailService {

    private final AttractionDetailMapper attractionDetailMapper;
    private final AttractionRecommendMapper attractionRecommendMapper;
    private final FoodDetailMapper foodDetailMapper;
    private final FoodRecommendMapper foodRecommendMapper;
    private final SouvenirDetailMapper souvenirDetailMapper;
    private final SouvenirSellMapper souvenirSellMapper;

    @Autowired
    public DetailServiceImpl(
            AttractionDetailMapper attractionDetailMapper,
            AttractionRecommendMapper attractionRecommendMapper,
            FoodDetailMapper foodDetailMapper,
            FoodRecommendMapper foodRecommendMapper,
            SouvenirDetailMapper souvenirDetailMapper,
            SouvenirSellMapper souvenirSellMapper) {
        this.attractionDetailMapper = attractionDetailMapper;
        this.attractionRecommendMapper = attractionRecommendMapper;
        this.foodDetailMapper = foodDetailMapper;
        this.foodRecommendMapper = foodRecommendMapper;
        this.souvenirDetailMapper = souvenirDetailMapper;
        this.souvenirSellMapper = souvenirSellMapper;
    }

    @Override
    public HashMap<String, Object> getAttractionDetail(Integer id) {
        HashMap<String, Object> result = new HashMap<>();

        if (id == null || id <= 0) {
            result.put("code", 400);
            result.put("message", "参数错误，景点ID不能为空");
            return result;
        }

        Attraction attraction = attractionDetailMapper.selectAttractionById(id);

        if (attraction == null) {
            result.put("code", 404);
            result.put("message", "未找到该景点信息");
            return result;
        }

        Map<String, Object> attractionData = new HashMap<>();
        attractionData.put("id", attraction.getId());
        attractionData.put("name", attraction.getName());
        attractionData.put("introduce", attraction.getIntroduce());
        attractionData.put("feature", attraction.getFeature());
        attractionData.put("openTime", attraction.getOpenTime());
        attractionData.put("recommend", attraction.getRecommend());
        attractionData.put("isHot", attraction.getIsHot());
        attractionData.put("photo", attraction.getPhoto());

        String photoStr = attraction.getPhoto();
        if (photoStr != null && !photoStr.isEmpty()) {
            String[] photos = photoStr.split(",");
            for (int i = 0; i < photos.length; i++) {
                if (photos[i].startsWith("file:/")) {
                    String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                    photos[i] = "/img/" + fileName;
                }
            }
            attractionData.put("imgUrls", photos);
        } else {
            attractionData.put("imgUrls", new String[]{"/static/default-attraction.jpg"});
        }

        String featureStr = attraction.getFeature();
        if (featureStr != null && !featureStr.isEmpty()) {
            attractionData.put("features", featureStr.split("、"));
        } else {
            attractionData.put("features", new String[0]);
        }

        List<AttractionRecommend> recommends = attractionRecommendMapper.selectByAttractionId(id);
        List<Map<String, Object>> recommendList = new ArrayList<>();

        if (recommends != null) {
            for (AttractionRecommend recommend : recommends) {
                Map<String, Object> recommendMap = new HashMap<>();
                recommendMap.put("id", recommend.getId());
                recommendMap.put("reason", recommend.getReason());
                recommendMap.put("userId", recommend.getUserId());
                recommendMap.put("createTime", recommend.getCreateTime());
                recommendMap.put("address", recommend.getAddress());
                recommendMap.put("photo", recommend.getPhoto());
                recommendMap.put("nearArea", recommend.getNearArea());

                String recommendPhoto = recommend.getPhoto();
                if (recommendPhoto != null && !recommendPhoto.isEmpty()) {
                    String[] photos = recommendPhoto.split(",");
                    for (int i = 0; i < photos.length; i++) {
                        if (photos[i].startsWith("file:/")) {
                            String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                            photos[i] = "/img/" + fileName;
                        }
                    }
                    recommendMap.put("photoUrls", photos);
                } else {
                    recommendMap.put("photoUrls", new String[]{"/static/default-recommend.jpg"});
                }
                recommendList.add(recommendMap);
            }
        }

        result.put("code", 200);
        result.put("message", "获取景点详情成功");
        result.put("data", attractionData);
        result.put("recommends", recommendList);

        return result;
    }

    @Override
    public HashMap<String, Object> getFoodDetail(Integer id) {
        HashMap<String, Object> result = new HashMap<>();

        if (id == null || id <= 0) {
            result.put("code", 400);
            result.put("message", "参数错误，美食ID不能为空");
            return result;
        }

        Food food = foodDetailMapper.selectFoodById(id);

        if (food == null) {
            result.put("code", 404);
            result.put("message", "未找到该美食信息");
            return result;
        }

        Map<String, Object> foodData = new HashMap<>();
        foodData.put("id", food.getId());
        foodData.put("name", food.getName());
        foodData.put("introduce", food.getIntroduce());
        foodData.put("taste", food.getTaste());
        foodData.put("cookway", food.getCookway());
        foodData.put("recommend", food.getRecommend());
        foodData.put("isHot", food.getIsHot());
        foodData.put("photo", food.getPhoto());

        String photoStr = food.getPhoto();
        if (photoStr != null && !photoStr.isEmpty()) {
            String[] photos = photoStr.split(",");
            for (int i = 0; i < photos.length; i++) {
                if (photos[i].startsWith("file:/")) {
                    String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                    photos[i] = "/img/" + fileName;
                }
            }
            foodData.put("imgUrls", photos);
        } else {
            foodData.put("imgUrls", new String[]{"/static/default-food.jpg"});
        }

        String tasteStr = food.getTaste();
        if (tasteStr != null && !tasteStr.isEmpty()) {
            foodData.put("tastes", tasteStr.split("、"));
        } else {
            foodData.put("tastes", new String[0]);
        }

        List<FoodRecommend> recommends = foodRecommendMapper.selectByFoodId(id);
        List<Map<String, Object>> recommendList = new ArrayList<>();

        if (recommends != null) {
            for (FoodRecommend recommend : recommends) {
                Map<String, Object> recommendMap = new HashMap<>();
                recommendMap.put("id", recommend.getId());
                recommendMap.put("reason", recommend.getReason());
                recommendMap.put("userId", recommend.getUserId());
                recommendMap.put("createTime", recommend.getCreateTime());
                recommendMap.put("address", recommend.getAddress());
                recommendMap.put("photo", recommend.getPhoto());
                recommendMap.put("nearArea", recommend.getNearArea());

                String recommendPhoto = recommend.getPhoto();
                if (recommendPhoto != null && !recommendPhoto.isEmpty()) {
                    String[] photos = recommendPhoto.split(",");
                    for (int i = 0; i < photos.length; i++) {
                        if (photos[i].startsWith("file:/")) {
                            String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                            photos[i] = "/img/" + fileName;
                        }
                    }
                    recommendMap.put("photoUrls", photos);
                } else {
                    recommendMap.put("photoUrls", new String[]{"/static/default-recommend.jpg"});
                }
                recommendList.add(recommendMap);
            }
        }

        result.put("code", 200);
        result.put("message", "获取美食详情成功");
        result.put("data", foodData);
        result.put("recommends", recommendList);

        return result;
    }

    @Override
    public HashMap<String, Object> getSouvenirDetail(Integer id) {
        HashMap<String, Object> result = new HashMap<>();

        if (id == null || id <= 0) {
            result.put("code", 400);
            result.put("message", "参数错误，周边ID不能为空");
            return result;
        }

        Souvenir souvenir = souvenirDetailMapper.selectSouvenirById(id);

        if (souvenir == null) {
            result.put("code", 404);
            result.put("message", "未找到该周边信息");
            return result;
        }

        Map<String, Object> souvenirData = new HashMap<>();
        souvenirData.put("id", souvenir.getId());
        souvenirData.put("name", souvenir.getName());
        souvenirData.put("introduce", souvenir.getIntroduce());
        souvenirData.put("category", souvenir.getCategory());
        souvenirData.put("price", souvenir.getPrice());
        souvenirData.put("stock", souvenir.getStock());
        souvenirData.put("sellCount", souvenir.getSellCount());
        souvenirData.put("createTime", souvenir.getCreateTime());
        souvenirData.put("photo", souvenir.getPhoto());
        souvenirData.put("recommend", souvenir.getRecommend());
        souvenirData.put("isHot", souvenir.getIsHot());

        String photoStr = souvenir.getPhoto();
        if (photoStr != null && !photoStr.isEmpty()) {
            String[] photos = photoStr.split(",");
            for (int i = 0; i < photos.length; i++) {
                if (photos[i].startsWith("file:/")) {
                    String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                    photos[i] = "/img/" + fileName;
                } else if (!photos[i].startsWith("http") && !photos[i].startsWith("/")) {
                    photos[i] = "/img/" + photos[i];
                }
            }
            souvenirData.put("imgUrls", photos);
        } else {
            souvenirData.put("imgUrls", new String[]{"/static/default-souvenir.jpg"});
        }

        List<SouvenirSell> sells = souvenirSellMapper.selectBySouvenirId(id);
        List<Map<String, Object>> sellList = new ArrayList<>();

        if (sells != null) {
            for (SouvenirSell sell : sells) {
                Map<String, Object> sellMap = new HashMap<>();
                sellMap.put("id", sell.getId());
                sellMap.put("evaluate", sell.getEvaluate());
                sellMap.put("userId", sell.getUserId());
                sellMap.put("buyTime", sell.getBuyTime());
                sellMap.put("address", sell.getAddress());
                sellMap.put("photo", sell.getPhoto());
                sellMap.put("isCheck", sell.getIsCheck());

                String sellPhoto = sell.getPhoto();
                if (sellPhoto != null && !sellPhoto.isEmpty()) {
                    String[] photos = sellPhoto.split(",");
                    for (int i = 0; i < photos.length; i++) {
                        if (photos[i].startsWith("file:/")) {
                            String fileName = photos[i].substring(photos[i].lastIndexOf("/") + 1);
                            photos[i] = "/img/" + fileName;
                        } else if (!photos[i].startsWith("http") && !photos[i].startsWith("/")) {
                            photos[i] = "/img/" + photos[i];
                        }
                    }
                    sellMap.put("photoUrls", photos);
                } else {
                    sellMap.put("photoUrls", new String[0]);
                }
                sellList.add(sellMap);
            }
        }

        result.put("code", 200);
        result.put("message", "获取周边详情成功");
        result.put("data", souvenirData);
        result.put("sells", sellList);

        return result;
    }
}