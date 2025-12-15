package com.chaoshan.mapper.Attraction;

import com.chaoshan.entity.Attraction;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AttractionMapper {

    List<Attraction> selectHotAttractions();

    List<Attraction> selectAllAttractions();

    Attraction selectAttractionById(Integer id);
}





