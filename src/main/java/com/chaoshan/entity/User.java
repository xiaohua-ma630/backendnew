package com.chaoshan.entity;

import lombok.Data;

import java.util.Date;

@Data
public class User {
    private Integer id;         // 用户ID
    private String username;    // 用户名
    private String avatar;      // 用户头像URL
    private String phone;       // 手机号（可选）
    private String password;    // 密码（可选）
    private Date createTime;    // 注册时间

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}