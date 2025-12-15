package com.chaoshan.service.cart;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface CartService {
    
    // 添加商品到购物车
    HashMap<String, Object> addToCart(Integer userId, Integer souvenirId, Integer quantity);
    
    // 获取用户的购物车列表
    HashMap<String, Object> getCartList(Integer userId);
    
    // 更新购物车商品数量
    HashMap<String, Object> updateQuantity(Integer cartId, Integer quantity);
    
    // 删除购物车项
    HashMap<String, Object> deleteCartItem(Integer cartId);
    
    // 清空购物车
    HashMap<String, Object> clearCart(Integer userId);
    
    // 结算购物车（批量购买）
    HashMap<String, Object> checkout(Integer userId, String address, List<Map<String, Object>> items);
}

