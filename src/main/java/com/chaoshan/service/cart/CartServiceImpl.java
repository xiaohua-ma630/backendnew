package com.chaoshan.service.cart;

import com.chaoshan.entity.Cart;
import com.chaoshan.entity.Souvenir;
import com.chaoshan.entity.SouvenirSell;
import com.chaoshan.mapper.cart.CartMapper;
import com.chaoshan.mapper.home.SouvenirMapper;
import com.chaoshan.mapper.detai.SouvenirSellMapper;
import com.chaoshan.utils.SouvenirImageUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Autowired
    private SouvenirMapper souvenirMapper;

    @Autowired
    private SouvenirSellMapper souvenirSellMapper;

    @Override
    @Transactional
    public HashMap<String, Object> addToCart(Integer userId, Integer souvenirId, Integer quantity) {
        HashMap<String, Object> result = new HashMap<>();
        
        try {
            // 参数验证
            if (userId == null || userId <= 0) {
                result.put("code", 400);
                result.put("message", "用户ID不能为空");
                return result;
            }
            
            if (souvenirId == null || souvenirId <= 0) {
                result.put("code", 400);
                result.put("message", "周边ID不能为空");
                return result;
            }
            
            if (quantity == null || quantity <= 0) {
                result.put("code", 400);
                result.put("message", "商品数量必须大于0");
                return result;
            }
            
            // 检查商品是否存在
            Souvenir souvenir = souvenirMapper.selectSouvenirById(souvenirId);
            if (souvenir == null) {
                result.put("code", 404);
                result.put("message", "商品不存在");
                return result;
            }
            
            // 检查库存
            if (souvenir.getStock() < quantity) {
                result.put("code", 400);
                result.put("message", "库存不足，当前库存：" + souvenir.getStock());
                return result;
            }
            
            // 检查购物车中是否已存在该商品
            Cart existingCart = cartMapper.selectByUserIdAndSouvenirId(userId, souvenirId);
            
            if (existingCart != null) {
                // 如果已存在，更新数量
                int newQuantity = existingCart.getQuantity() + quantity;
                if (souvenir.getStock() < newQuantity) {
                    result.put("code", 400);
                    result.put("message", "库存不足，当前库存：" + souvenir.getStock() + "，购物车已有：" + existingCart.getQuantity());
                    return result;
                }
                cartMapper.updateQuantity(existingCart.getId(), newQuantity);
                result.put("code", 200);
                result.put("message", "购物车商品数量已更新");
            } else {
                // 如果不存在，新增购物车项
                Cart cart = new Cart();
                cart.setUserId(userId);
                cart.setSouvenirId(souvenirId);
                cart.setQuantity(quantity);
                cartMapper.insert(cart);
                result.put("code", 200);
                result.put("message", "商品已添加到购物车");
            }
            
        } catch (Exception e) {
            result.put("code", 500);
            String errorMsg = e.getMessage();
            if (errorMsg == null || errorMsg.isEmpty()) {
                errorMsg = "添加购物车失败，请检查数据库连接和表结构";
            }
            result.put("message", "添加购物车失败：" + errorMsg);
            System.err.println("添加购物车异常：" + e.getClass().getName() + " - " + errorMsg);
            e.printStackTrace();
        }
        
        return result;
    }

    @Override
    public HashMap<String, Object> getCartList(Integer userId) {
        HashMap<String, Object> result = new HashMap<>();
        
        try {
            if (userId == null || userId <= 0) {
                result.put("code", 400);
                result.put("message", "用户ID不能为空");
                result.put("data", new ArrayList<>());
                return result;
            }
            
            // 查询购物车列表
            List<Cart> cartList = cartMapper.selectByUserId(userId);
            
            // 组装返回数据，包含商品详情
            List<Map<String, Object>> cartDataList = new ArrayList<>();
            
            if (cartList != null && !cartList.isEmpty()) {
                for (Cart cart : cartList) {
                    Map<String, Object> cartData = new HashMap<>();
                    cartData.put("id", cart.getId());
                    cartData.put("quantity", cart.getQuantity());
                    cartData.put("createTime", cart.getCreateTime());
                    cartData.put("updateTime", cart.getUpdateTime());
                    
                    // 查询商品详情
                    Souvenir souvenir = souvenirMapper.selectSouvenirById(cart.getSouvenirId());
                    if (souvenir != null) {
                        // 处理图片URL
                        SouvenirImageUtils.handleSingleSouvenirImgUrl(souvenir);
                        
                        Map<String, Object> souvenirData = new HashMap<>();
                        souvenirData.put("id", souvenir.getId());
                        souvenirData.put("name", souvenir.getName());
                        souvenirData.put("introduce", souvenir.getIntroduce());
                        souvenirData.put("category", souvenir.getCategory());
                        souvenirData.put("price", souvenir.getPrice());
                        souvenirData.put("stock", souvenir.getStock());
                        souvenirData.put("photo", souvenir.getPhoto());
                        souvenirData.put("imgUrls", souvenir.getImgUrls());
                        
                        cartData.put("souvenir", souvenirData);
                        cartData.put("subtotal", souvenir.getPrice() * cart.getQuantity()); // 小计
                    }
                    
                    cartDataList.add(cartData);
                }
            }
            
            result.put("code", 200);
            result.put("message", "获取购物车列表成功");
            result.put("data", cartDataList);
            
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取购物车列表失败：" + e.getMessage());
            result.put("data", new ArrayList<>());
            e.printStackTrace();
        }
        
        return result;
    }

    @Override
    @Transactional
    public HashMap<String, Object> updateQuantity(Integer cartId, Integer quantity) {
        HashMap<String, Object> result = new HashMap<>();
        
        try {
            if (cartId == null || cartId <= 0) {
                result.put("code", 400);
                result.put("message", "购物车ID不能为空");
                return result;
            }
            
            if (quantity == null || quantity <= 0) {
                result.put("code", 400);
                result.put("message", "商品数量必须大于0");
                return result;
            }
            
            // 查询购物车项，获取商品信息
            Cart cart = cartMapper.selectById(cartId);
            if (cart == null) {
                result.put("code", 404);
                result.put("message", "购物车项不存在");
                return result;
            }
            
            // 检查商品库存
            Souvenir souvenir = souvenirMapper.selectSouvenirById(cart.getSouvenirId());
            if (souvenir == null) {
                result.put("code", 404);
                result.put("message", "商品不存在");
                return result;
            }
            
            if (souvenir.getStock() < quantity) {
                result.put("code", 400);
                result.put("message", "库存不足，当前库存：" + souvenir.getStock());
                return result;
            }
            
            cartMapper.updateQuantity(cartId, quantity);
            result.put("code", 200);
            result.put("message", "更新数量成功");
            
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新数量失败：" + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }

    @Override
    @Transactional
    public HashMap<String, Object> deleteCartItem(Integer cartId) {
        HashMap<String, Object> result = new HashMap<>();
        
        try {
            if (cartId == null || cartId <= 0) {
                result.put("code", 400);
                result.put("message", "购物车ID不能为空");
                return result;
            }
            
            cartMapper.deleteById(cartId);
            result.put("code", 200);
            result.put("message", "删除成功");
            
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }

    @Override
    @Transactional
    public HashMap<String, Object> clearCart(Integer userId) {
        HashMap<String, Object> result = new HashMap<>();
        
        try {
            if (userId == null || userId <= 0) {
                result.put("code", 400);
                result.put("message", "用户ID不能为空");
                return result;
            }
            
            cartMapper.deleteByUserId(userId);
            result.put("code", 200);
            result.put("message", "清空购物车成功");
            
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "清空购物车失败：" + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }

    @Override
    @Transactional
    public HashMap<String, Object> checkout(Integer userId, String address, List<Map<String, Object>> items) {
        HashMap<String, Object> result = new HashMap<>();
        List<Integer> orderIds = new ArrayList<>();
        
        try {
            // 参数验证
            if (userId == null || userId <= 0) {
                result.put("code", 400);
                result.put("message", "用户ID不能为空");
                return result;
            }
            
            if (address == null || address.trim().isEmpty()) {
                result.put("code", 400);
                result.put("message", "收货地址不能为空");
                return result;
            }
            
            if (items == null || items.isEmpty()) {
                result.put("code", 400);
                result.put("message", "购物车项不能为空");
                return result;
            }
            
            // 验证所有购物车项并检查库存
            List<Cart> cartItems = new ArrayList<>();
            for (Map<String, Object> item : items) {
                Integer cartId = (Integer) item.get("cartId");
                Integer quantity = (Integer) item.get("quantity");
                
                if (cartId == null || cartId <= 0) {
                    result.put("code", 400);
                    result.put("message", "购物车ID不能为空");
                    return result;
                }
                
                if (quantity == null || quantity <= 0) {
                    result.put("code", 400);
                    result.put("message", "商品数量必须大于0");
                    return result;
                }
                
                // 查询购物车项
                Cart cart = cartMapper.selectById(cartId);
                if (cart == null) {
                    result.put("code", 404);
                    result.put("message", "购物车项不存在，ID: " + cartId);
                    return result;
                }
                
                // 验证购物车项属于当前用户
                if (!cart.getUserId().equals(userId)) {
                    result.put("code", 403);
                    result.put("message", "无权操作该购物车项");
                    return result;
                }
                
                // 检查商品库存
                Souvenir souvenir = souvenirMapper.selectSouvenirById(cart.getSouvenirId());
                if (souvenir == null) {
                    result.put("code", 404);
                    result.put("message", "商品不存在，ID: " + cart.getSouvenirId());
                    return result;
                }
                
                if (souvenir.getStock() < quantity) {
                    result.put("code", 400);
                    result.put("message", "商品库存不足：" + souvenir.getName() + "，当前库存：" + souvenir.getStock() + "，需要：" + quantity);
                    return result;
                }
                
                cartItems.add(cart);
            }
            
            // 执行批量购买
            for (Cart cart : cartItems) {
                Map<String, Object> item = items.stream()
                    .filter(i -> {
                        Object cartIdObj = i.get("cartId");
                        return cartIdObj != null && cartIdObj.equals(cart.getId());
                    })
                    .findFirst()
                    .orElse(null);
                
                if (item == null) continue;
                
                Integer quantity = (Integer) item.get("quantity");
                
                // 为每个数量创建购买记录（根据数据库设计，每次购买一条记录）
                for (int i = 0; i < quantity; i++) {
                    SouvenirSell sell = new SouvenirSell();
                    sell.setSouvenirId(cart.getSouvenirId());
                    sell.setUserId(userId);
                    sell.setAddress(address);
                    sell.setEvaluate(null); // 购买时暂无评价
                    sell.setPhoto(null); // 购买时暂无图片
                    souvenirSellMapper.insert(sell);
                    orderIds.add(sell.getId());
                }
                
                // 更新库存和销量（触发器会自动更新销量，但为了安全我们也更新）
                int updateResult = souvenirMapper.updateStockAndSellCount(cart.getSouvenirId(), quantity);
                if (updateResult == 0) {
                    throw new RuntimeException("更新库存失败，商品ID: " + cart.getSouvenirId());
                }
                
                // 删除购物车项
                cartMapper.deleteById(cart.getId());
            }
            
            result.put("code", 200);
            result.put("message", "购买成功");
            result.put("orderIds", orderIds);
            
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "结算失败：" + e.getMessage());
            e.printStackTrace();
            throw e; // 回滚事务
        }
        
        return result;
    }
}

