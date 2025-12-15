package com.chaoshan.mapper.home;

import com.chaoshan.entity.Food;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface HomeFoodMapper {
    // 查询热门美食（is_hot=1）
    List<Food> selectHotFoods();
}