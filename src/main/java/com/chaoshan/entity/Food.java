package com.chaoshan.entity;

import lombok.Data;

@Data
public class Food {
    private Integer id;             // 美食ID
    private String name;            // 美食名称
    private String introduce;       // 美食介绍
    private String taste;           // 口味描述
    private String cookway;         // 烹饪方式
    private Integer recommend;      // 推荐次数
    private Integer isHot;          // 是否热门（1=是，0=否）
    private String[] imgUrls;       // 图片URL数组（数据库存储格式建议：逗号分隔的字符串，如"url1,url2,url3"）
    private String photo;
    private String[] tastes;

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

    public String getTaste() {
        return taste;
    }

    public void setTaste(String taste) {
        this.taste = taste;
    }

    public String getCookway() {
        return cookway;
    }

    public void setCookway(String cookway) {
        this.cookway = cookway;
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

    public String[] getImgUrls() {
        return imgUrls;
    }

    public void setImgUrls(String[] imgUrls) {
        this.imgUrls = imgUrls;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String[] getTastes() {
        return tastes;
    }

    public void setTastes(String[] tastes) {
        this.tastes = tastes;
    }
}
