package com.chaoshan.controller.souvenir;

import com.chaoshan.entity.Souvenir;
import com.chaoshan.service.souvenir.SouvenirService;
import com.chaoshan.service.cart.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/souvenir")
@CrossOrigin(origins = "*") // 允许跨域（前端可正常访问）
public class SouvenirController {

    @Autowired
    private SouvenirService souvenirService;

    @Autowired
    private CartService cartService;

    // 根路径：返回所有周边（兼容前端直接请求 /api/souvenir）
    @GetMapping({"", "/", "/list"})
    public HashMap<String, Object> getAllSouvenirsRoot() {
        return souvenirService.getAllSouvenirs();
    }

    @GetMapping("/all")
    public HashMap<String, Object> getAllSouvenirs() {
        return souvenirService.getAllSouvenirs();
    }

    @GetMapping("/hot")
    public HashMap<String, Object> getHotSouvenirs() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            List<Souvenir> hotSouvenirs = souvenirService.getHotSouvenirs();
            result.put("code", 200);
            result.put("message", "获取热门周边成功");
            result.put("data", hotSouvenirs);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取热门周边失败：" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/detail/{id}")
    public HashMap<String, Object> getSouvenirDetail(@PathVariable Long id) {
        HashMap<String, Object> result = new HashMap<>();
        try {
            Souvenir souvenir = souvenirService.getSouvenirById(id);
            if (souvenir != null) {
                result.put("code", 200);
                result.put("message", "获取周边详情成功");
                result.put("data", souvenir);
            } else {
                result.put("code", 404);
                result.put("message", "未找到该周边");
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取周边详情失败：" + e.getMessage());
        }
        return result;
    }

    /**
     * 在周边详情页添加商品到购物车
     * POST /api/souvenir/{id}/add-to-cart
     * 支持两种方式：
     * 1. 表单参数：userId, quantity (可选，默认为1)
     * 2. JSON请求体：{ userId: int, quantity: int(可选) }
     */
    @PostMapping("/{id}/add-to-cart")
    public HashMap<String, Object> addToCartFromDetail(
            @PathVariable Long id,
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false, defaultValue = "1") Integer quantity,
            @RequestBody(required = false) java.util.Map<String, Object> requestBody) {
        
        // 如果使用JSON请求体
        if (requestBody != null && !requestBody.isEmpty()) {
            Object userIdObj = requestBody.get("userId");
            Object quantityObj = requestBody.get("quantity");
            
            userId = userIdObj != null ? Integer.valueOf(userIdObj.toString()) : null;
            quantity = quantityObj != null ? Integer.valueOf(quantityObj.toString()) : 1;
        }
        
        // TODO: 从session/token获取userId
        if (userId == null || userId <= 0) {
            userId = 1; // 临时默认值，实际应从认证信息获取
        }
        
        return cartService.addToCart(userId, id.intValue(), quantity);
    }
}




