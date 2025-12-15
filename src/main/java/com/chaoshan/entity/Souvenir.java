package com.chaoshan.entity;

import lombok.Data;

@Data
public class Souvenir {
    private Integer id;             // 周边ID（主键）
    private String name;            // 周边名称（如潮绣手帕）
    private String introduce;       // 周边介绍（如非遗工艺）
    private String category;        // 商品分类（如非遗手作）
    private Double price;           // 商品价格
    private Integer recommend;      // 推荐次数（根据数据库表结构添加）
    private Integer stock;          // 库存数量
    private Integer isHot;          // 是否热门（1=是，0=否）（根据数据库表结构添加）
    private Integer sellCount;      // 销量（数据库字段为sell_count，驼峰映射）
    private String createTime;      // 上架时间（数据库字段为create_time，驼峰映射）
    private String photo;           // 图片URL字符串（数据库存储格式：逗号分隔，如"url1,url2"）
    private String[] imgUrls;       // 图片URL数组（用于前端展示，非数据库字段）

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getRecommend() {
        return recommend;
    }

    public void setRecommend(Integer recommend) {
        this.recommend = recommend;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getIsHot() {
        return isHot;
    }

    public void setIsHot(Integer isHot) {
        this.isHot = isHot;
    }

    public Integer getSellCount() {
        return sellCount;
    }

    public void setSellCount(Integer sellCount) {
        this.sellCount = sellCount;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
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
}