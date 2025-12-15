package com.chaoshan.controller.Attraction;

import com.chaoshan.entity.Attraction;
import com.chaoshan.service.Attraction.AttractionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/attraction")
@CrossOrigin(origins = "*") // 允许跨域（前端可正常访问）
public class AttractionController {

    @Autowired
    private AttractionService attractionService;

    @GetMapping("/all")
    public HashMap<String, Object> getAllAttractions() {
        return attractionService.getAllAttractions();
    }

    @GetMapping("/hot")
    public HashMap<String, Object> getHotAttractions() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<Attraction> hotAttractions = attractionService.getHotAttractions();
            result.put("code", 200);
            result.put("message", "获取热门景点成功");
            result.put("data", hotAttractions);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取热门景点失败：" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/detail/{id}")
    public HashMap<String, Object> getAttractionDetail(@PathVariable Long id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            Attraction attraction = attractionService.getAttractionById(id);
            if (attraction != null) {
                result.put("code", 200);
                result.put("message", "获取景点详情成功");
                result.put("data", attraction);
            } else {
                result.put("code", 404);
                result.put("message", "未找到该景点");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取景点详情失败：" + e.getMessage());
        }
        return result;
    }
}





