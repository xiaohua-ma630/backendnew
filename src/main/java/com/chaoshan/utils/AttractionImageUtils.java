package com.chaoshan.utils;

import com.chaoshan.entity.Attraction;
import java.util.List;

public class AttractionImageUtils {

    public static void handleAttractionImgUrls(List<Attraction> attractions) {
        if (attractions == null || attractions.isEmpty()) {
            return;
        }
        attractions.forEach(attraction -> handleSingleAttractionImgUrl(attraction));
    }

    public static void handleSingleAttractionImgUrl(Attraction attraction) {
        if (attraction == null) {
            return;
        }
        String photoStr = attraction.getPhoto();
        if (photoStr != null && !photoStr.trim().isEmpty()) {
            // 按逗号分割图片 URL 字符串（兼容多个空格/制表符的情况）
            String[] imgUrls = photoStr.split("\\s*,\\s*");
            // 补充图片路径前缀（如果后端图片存储在 /img 目录下）
            for (int i = 0; i < imgUrls.length; i++) {
                String url = imgUrls[i];
                if (!url.startsWith("http") && !url.startsWith("/")) {
                    imgUrls[i] = "/img/" + url; // 适配前端图片访问路径
                }
            }
            attraction.setImgUrls(imgUrls);
        } else {
            attraction.setImgUrls(new String[0]); // 空数组避免前端报错
        }
    }
}





