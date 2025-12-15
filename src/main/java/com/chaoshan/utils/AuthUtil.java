package com.chaoshan.utils;

import com.chaoshan.entity.User;
import com.chaoshan.mapper.login.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Component // 交给Spring管理
public class AuthUtil {

    // 注入UserMapper操作数据库
    private static UserMapper userMapper;

    @Autowired
    public void setUserMapper(UserMapper mapper) {
        userMapper = mapper;
    }

    // --------------------- 验证码逻辑（保持不变） ---------------------
    private static final Map<String, String> CAPTCHA_MAP = new HashMap<>();
    private static final Map<String, Long> CAPTCHA_EXPIRE_MAP = new HashMap<>();
    private static final long CAPTCHA_EXPIRE_MINUTES = 5;

    public static String generate6DigitCaptcha() {
        Random random = new Random();
        int captchaNum = random.nextInt(900000) + 100000;
        return String.valueOf(captchaNum);
    }

    public static void saveCaptcha(String phone, String captcha) {
        CAPTCHA_MAP.put(phone, captcha);
        CAPTCHA_EXPIRE_MAP.put(phone, System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(CAPTCHA_EXPIRE_MINUTES));
        System.out.println("【验证码】手机号：" + phone + "，验证码：" + captcha + "（有效期5分钟）");
    }

    public static String getCaptcha(String phone) {
        if (!CAPTCHA_MAP.containsKey(phone)) return null;
        Long expireTime = CAPTCHA_EXPIRE_MAP.get(phone);
        if (System.currentTimeMillis() > expireTime) {
            removeCaptcha(phone);
            return null;
        }
        return CAPTCHA_MAP.get(phone);
    }

    public static void removeCaptcha(String phone) {
        CAPTCHA_MAP.remove(phone);
        CAPTCHA_EXPIRE_MAP.remove(phone);
    }

    // --------------------- 用户操作（修改为数据库交互） ---------------------
    // 检查用户是否已注册（通过手机号）
    public static boolean userExists(String phone) {
        User user = userMapper.selectByPhone(phone);
        return user != null;
    }

    // 创建用户（注册）
    public static User createUser(String phone, String password) {
        User user = new User();
        user.setPhone(phone);
        user.setPassword(password); // 实际项目需加密存储（如BCrypt）
        user.setUsername(phone);    // 默认用户名为手机号
        userMapper.insert(user);    // 插入数据库
        return user;
    }

    // 根据手机号获取用户
    public static User getUserByPhone(String phone) {
        return userMapper.selectByPhone(phone);
    }

    // 验证密码（实际项目需解密验证）
    public static boolean checkPassword(User user, String password) {
        return user.getPassword().equals(password);
    }

    // --------------------- 参数校验（保持不变） ---------------------
    public static boolean isCaptchaEmpty(String captcha) {
        return captcha == null || captcha.trim().isEmpty() || captcha.trim().length() != 6;
    }

    public static boolean isPhoneInvalid(String phone) {
        return phone == null || phone.trim().isEmpty() || !phone.matches("^1[3-9]\\d{9}$");
    }

    public static boolean isPasswordInvalid(String password) {
        return password == null || password.trim().isEmpty() || password.trim().length() < 6;
    }
}