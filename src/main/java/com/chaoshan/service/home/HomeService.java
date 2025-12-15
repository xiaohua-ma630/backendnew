package com.chaoshan.service.home;

import com.chaoshan.entity.Attraction;
import com.chaoshan.entity.Food;
import java.util.HashMap;
import java.util.List;

public interface HomeService {
    // 获取首页热门数据（包含美食和景点）
    HashMap<String, Object> getHomeHotData();
}