package com.chaoshan.mapper.cart;

import com.chaoshan.entity.Cart;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface CartMapper {
    
    // 根据用户ID查询购物车列表
    List<Cart> selectByUserId(@Param("userId") Integer userId);
    
    // 根据ID查询购物车项
    Cart selectById(@Param("id") Integer id);
    
    // 根据用户ID和周边ID查询购物车项（用于判断是否已存在）
    Cart selectByUserIdAndSouvenirId(@Param("userId") Integer userId, @Param("souvenirId") Integer souvenirId);
    
    // 插入购物车项
    int insert(Cart cart);
    
    // 更新购物车项数量
    int updateQuantity(@Param("id") Integer id, @Param("quantity") Integer quantity);
    
    // 删除购物车项
    int deleteById(@Param("id") Integer id);
    
    // 根据用户ID删除所有购物车项
    int deleteByUserId(@Param("userId") Integer userId);
}

