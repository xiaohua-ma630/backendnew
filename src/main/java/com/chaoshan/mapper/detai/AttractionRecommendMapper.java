package com.chaoshan.mapper.detai;

import com.chaoshan.entity.AttractionRecommend;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface AttractionRecommendMapper {
    // 根据景点ID查询推荐记录
    List<AttractionRecommend> selectByAttractionId(@Param("attractionId") Integer attractionId);
}