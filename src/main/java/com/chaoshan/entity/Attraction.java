package com.chaoshan.entity;

import lombok.Data;

@Data
public class Attraction {
    private Integer id;             // 景点ID
    private String name;            // 景点名称
    private String introduce;       // 景点介绍
    private String feature;         // 景点特色
    private String openTime;        // 开放时间（数据库字段为open_time，驼峰映射）
    private Integer recommend;      // 推荐次数
    private Integer isHot;          // 是否热门（1=是，0=否）
    private String photo;       // 图片URL数组（数据库存储格式建议：逗号分隔的字符串，如"url1,url2,url3"）
    private String[] imgUrls;
    private String[] features;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIntroduce() {
        return introduce;
    }

    public void setIntroduce(String introduce) {
        this.introduce = introduce;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }

    public Integer getRecommend() {
        return recommend;
    }

    public void setRecommend(Integer recommend) {
        this.recommend = recommend;
    }

    public Integer getIsHot() {
        return isHot;
    }

    public void setIsHot(Integer isHot) {
        this.isHot = isHot;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String[] getImgUrls() {
        return imgUrls;
    }

    public void setImgUrls(String[] imgUrls) {
        this.imgUrls = imgUrls;
    }

    public String[] getFeatures() {
        return features;
    }

    public void setFeatures(String[] features) {
        this.features = features;
    }
}