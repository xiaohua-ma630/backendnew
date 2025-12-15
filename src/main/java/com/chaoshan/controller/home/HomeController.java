package com.chaoshan.controller.home;

import com.chaoshan.service.home.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;

@RestController
@RequestMapping("/api/home")  // 接口前缀，与前端请求对应
public class HomeController {

    @Autowired
    private HomeService homeService;

    // 获取首页热门数据（供前端home.vue调用）
    @GetMapping("/hot-data")
    public HashMap<String, Object> getHotData() {
        return homeService.getHomeHotData();
    }
}