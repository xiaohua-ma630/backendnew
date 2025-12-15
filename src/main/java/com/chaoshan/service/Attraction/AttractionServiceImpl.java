package com.chaoshan.service.Attraction;

import com.chaoshan.entity.Attraction;
import com.chaoshan.mapper.Attraction.AttractionMapper;
import com.chaoshan.utils.AttractionImageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;

@Service
public class AttractionServiceImpl implements AttractionService {

    @Autowired
    private AttractionMapper attractionMapper;

    @Override
    public HashMap<String, Object> getAllAttractions() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            // 1. 查询数据库原始数据
            List<Attraction> attractionList = attractionMapper.selectAllAttractions();
            // 2. 处理图片 URL（核心：与 HomeAttraction 保持一致）
            AttractionImageUtils.handleAttractionImgUrls(attractionList);

            result.put("code", 200);
            result.put("message", "获取所有景点成功");
            result.put("data", attractionList); // 返回处理后的数据
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取所有景点失败：" + e.getMessage());
            result.put("data", null);
        }
        return result;
    }

    @Override
    public List<Attraction> getHotAttractions() {
        // 1. 查询热门景点
        List<Attraction> hotAttractions = attractionMapper.selectHotAttractions();
        // 2. 处理图片 URL
        AttractionImageUtils.handleAttractionImgUrls(hotAttractions);
        return hotAttractions;
    }

    @Override
    public Attraction getAttractionById(Long attractionId) {
        if (attractionId == null || attractionId <= 0 || attractionId > Integer.MAX_VALUE) {
            return null;
        }
        // 1. 按 ID 查询景点
        Attraction attraction = attractionMapper.selectAttractionById(attractionId.intValue());
        // 2. 处理单个景点的图片 URL
        AttractionImageUtils.handleSingleAttractionImgUrl(attraction);
        return attraction;
    }
}





