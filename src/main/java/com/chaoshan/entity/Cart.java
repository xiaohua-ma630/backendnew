package com.chaoshan.entity;

public class Cart {
    private Integer id;             // 购物车ID（主键）
    private Integer userId;         // 用户ID（外键）
    private Integer souvenirId;     // 周边ID（外键）
    private Integer quantity;       // 商品数量
    private String createTime;      // 创建时间（数据库字段为create_time，驼峰映射）
    private String updateTime;      // 更新时间（数据库字段为update_time，驼峰映射）

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getSouvenirId() {
        return souvenirId;
    }

    public void setSouvenirId(Integer souvenirId) {
        this.souvenirId = souvenirId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}









