package com.chaoshan.entity;

import lombok.Data;

@Data
public class AttractionRecommend {
    private Integer id;             // 推荐记录ID
    private Integer attractionId;   // 关联景点ID
    private Integer userId;         // 推荐用户ID
    private String address;         // 推荐地址
    private String photo;           // 推荐图片
    private String nearArea;        // 周边信息
    private String reason;          // 推荐理由
    private String createTime;      // 推荐时间
    private User user;              // 关联用户实体
    private String[] photoUrls;     // 拆分后的图片URL数组

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAttractionId() {
        return attractionId;
    }

    public void setAttractionId(Integer attractionId) {
        this.attractionId = attractionId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getNearArea() {
        return nearArea;
    }

    public void setNearArea(String nearArea) {
        this.nearArea = nearArea;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String[] getPhotoUrls() {
        return photoUrls;
    }

    public void setPhotoUrls(String[] photoUrls) {
        this.photoUrls = photoUrls;
    }
}