package com.chaoshan.service.detail;

import java.util.HashMap;

public interface DetailService {
    // 获取景点详情
    HashMap<String, Object> getAttractionDetail(Integer id);

    // 获取美食详情
    HashMap<String, Object> getFoodDetail(Integer id);

    // 获取周边详情
    HashMap<String, Object> getSouvenirDetail(Integer id);
}