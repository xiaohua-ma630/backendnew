package com.chaoshan.mapper.detai;

import com.chaoshan.entity.Souvenir;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SouvenirDetailMapper {
    Souvenir selectSouvenirById(@Param("id") Integer id);
}




