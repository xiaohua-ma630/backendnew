package com.chaoshan.entity;

public class SouvenirSell {
    private Integer id;             // 交易记录ID（主键）
    private Integer souvenirId;      // 关联周边ID（外键）
    private Integer userId;         // 购买用户ID（外键）
    private String buyTime;         // 购买时间（数据库字段为buy_time，驼峰映射）
    private String address;         // 收货地址
    private String evaluate;        // 用户评价
    private String photo;           // 买家秀图片列表，逗号分隔
    private String[] photoUrls;     // 图片URL数组（用于前端展示，非数据库字段）
    private Integer isCheck;        // 是否审核通过（1=是，0=否）

    // 手动添加getter和setter方法以确保编译通过
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getSouvenirId() {
        return souvenirId;
    }

    public void setSouvenirId(Integer souvenirId) {
        this.souvenirId = souvenirId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getBuyTime() {
        return buyTime;
    }

    public void setBuyTime(String buyTime) {
        this.buyTime = buyTime;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEvaluate() {
        return evaluate;
    }

    public void setEvaluate(String evaluate) {
        this.evaluate = evaluate;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String[] getPhotoUrls() {
        return photoUrls;
    }

    public void setPhotoUrls(String[] photoUrls) {
        this.photoUrls = photoUrls;
    }

    public Integer getIsCheck() {
        return isCheck;
    }

    public void setIsCheck(Integer isCheck) {
        this.isCheck = isCheck;
    }
}




