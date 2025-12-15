package com.chaoshan.utils;

import java.util.Random;

/**
 * 验证码生成工具类
 */
public class CaptchaUtils {

    // 生成6位数字验证码
    public static String generate6DigitCaptcha() {
        Random random = new Random();
        // 生成100000-999999之间的随机数
        int captchaNum = random.nextInt(900000) + 100000;
        return String.valueOf(captchaNum);
    }

    // 生成指定长度验证码（数字+字母）
    public static String generateCaptcha(int length) {
        String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}