package com.chaoshan.mapper.detai;

import com.chaoshan.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface AttractionDetailMapper {
    // 根据ID查询景点详情
    Attraction selectAttractionById(@Param("id") Integer id);
}