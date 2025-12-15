package com.chaoshan.mapper.detai;

import com.chaoshan.entity.FoodRecommend;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface FoodRecommendMapper {
    // 根据美食ID查询推荐记录
    List<FoodRecommend> selectByFoodId(@Param("foodId") Integer foodId);
}