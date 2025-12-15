package com.chaoshan.mapper.home;

import com.chaoshan.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface HomeAttractionMapper {
    // 查询热门景点（is_hot=1）
    List<Attraction> selectHotAttractions();
}