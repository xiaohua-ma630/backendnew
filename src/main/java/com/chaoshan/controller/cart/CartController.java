package com.chaoshan.controller.cart;

import com.chaoshan.service.cart.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*") // 允许跨域（前端可正常访问）
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * 添加商品到购物车
     * POST /api/cart/add
     * 支持两种方式：
     * 1. 表单参数：souvenirId, quantity, userId(可选)
     * 2. JSON请求体：{ souvenirId: int, quantity: int, userId: int(可选) }
     */
    @PostMapping("/add")
    public HashMap<String, Object> addToCart(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) Integer souvenirId,
            @RequestParam(required = false, defaultValue = "1") Integer quantity,
            @RequestBody(required = false) Map<String, Object> requestBody) {
        
        try {
            // 如果使用JSON请求体
            if (requestBody != null && !requestBody.isEmpty()) {
                Object souvenirIdObj = requestBody.get("souvenirId");
                Object quantityObj = requestBody.get("quantity");
                Object userIdObj = requestBody.get("userId");
                
                if (souvenirIdObj != null) {
                    souvenirId = Integer.valueOf(souvenirIdObj.toString());
                }
                if (quantityObj != null) {
                    quantity = Integer.valueOf(quantityObj.toString());
                }
                if (userIdObj != null) {
                    userId = Integer.valueOf(userIdObj.toString());
                }
            }
            
            // TODO: 从session/token获取userId
            if (userId == null || userId <= 0) {
                userId = 1; // 临时默认值，实际应从认证信息获取
            }
            
            if (souvenirId == null || souvenirId <= 0) {
                HashMap<String, Object> result = new HashMap<>();
                result.put("code", 400);
                result.put("message", "商品ID不能为空");
                return result;
            }
            
            System.out.println("添加购物车请求 - userId: " + userId + ", souvenirId: " + souvenirId + ", quantity: " + quantity);
            return cartService.addToCart(userId, souvenirId, quantity);
            
        } catch (Exception e) {
            HashMap<String, Object> result = new HashMap<>();
            result.put("code", 500);
            result.put("message", "请求参数错误：" + e.getMessage());
            System.err.println("添加购物车Controller异常：" + e.getMessage());
            e.printStackTrace();
            return result;
        }
    }

    /**
     * 获取当前用户的购物车列表
     * GET /api/cart/list
     * 注意：userId应该从session/token获取
     */
    @GetMapping("/list")
    public HashMap<String, Object> getCartList(@RequestParam(required = false) Integer userId) {
        // TODO: 从session/token获取userId
        if (userId == null) {
            userId = 1; // 临时默认值，实际应从认证信息获取
        }
        return cartService.getCartList(userId);
    }

    /**
     * 更新购物车商品数量
     * PUT /api/cart/update/:id
     * 参数：{ quantity: int }
     */
    @PutMapping("/update/{id}")
    public HashMap<String, Object> updateQuantity(
            @PathVariable Integer id,
            @RequestParam Integer quantity) {
        return cartService.updateQuantity(id, quantity);
    }

    /**
     * 删除购物车商品
     * DELETE /api/cart/delete/:id
     */
    @DeleteMapping("/delete/{id}")
    public HashMap<String, Object> deleteCartItem(@PathVariable Integer id) {
        return cartService.deleteCartItem(id);
    }

    /**
     * 清空购物车
     * DELETE /api/cart/clear
     * 注意：userId应该从session/token获取
     */
    @DeleteMapping("/clear")
    public HashMap<String, Object> clearCart(@RequestParam(required = false) Integer userId) {
        // TODO: 从session/token获取userId
        if (userId == null) {
            userId = 1; // 临时默认值，实际应从认证信息获取
        }
        return cartService.clearCart(userId);
    }

    /**
     * 结算购物车（批量购买）
     * POST /api/cart/checkout
     * 参数：{ address: string, items: [{ cartId: int, quantity: int }] }
     * 注意：userId应该从session/token获取
     */
    @PostMapping("/checkout")
    public HashMap<String, Object> checkout(
            @RequestParam(required = false) Integer userId,
            @RequestBody Map<String, Object> request) {
        // TODO: 从session/token获取userId
        if (userId == null) {
            userId = 1; // 临时默认值，实际应从认证信息获取
        }
        
        String address = (String) request.get("address");
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> items = (List<Map<String, Object>>) request.get("items");
        
        return cartService.checkout(userId, address, items);
    }
}

