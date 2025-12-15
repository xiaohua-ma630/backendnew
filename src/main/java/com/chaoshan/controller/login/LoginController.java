package com.chaoshan.controller.login;

import com.chaoshan.entity.User;
import com.chaoshan.utils.AuthUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 登录注册接口控制器
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // 允许跨域（前端调试用）
public class LoginController {

    // 注入AuthUtil（关键：确保能操作数据库）
    @Autowired
    private AuthUtil authUtil;

    /**
     * 1. 获取验证码
     */
    @GetMapping("/getCaptcha")
    public Map<String, Object> getCaptcha(@RequestParam String phone) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 校验手机号格式
            if (AuthUtil.isPhoneInvalid(phone)) {
                result.put("code", 400);
                result.put("msg", "手机号格式错误（请输入11位有效手机号）");
                return result;
            }
            // 生成并保存验证码
            String captcha = AuthUtil.generate6DigitCaptcha();
            AuthUtil.saveCaptcha(phone, captcha);
            result.put("code", 200);
            result.put("msg", "验证码已生成（查看后端控制台）");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "生成验证码失败：" + e.getMessage());
            e.printStackTrace(); // 调试用：打印异常栈
        }
        return result;
    }

    /**
     * 2. 用户注册
     */
    @PostMapping("/register")
    public Map<String, Object> register(
            @RequestParam String phone,
            @RequestParam String captcha,
            @RequestParam String password) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 1. 基础参数校验
            if (AuthUtil.isPhoneInvalid(phone)) {
                result.put("code", 400);
                result.put("msg", "手机号格式错误");
                return result;
            }
            if (AuthUtil.isPasswordInvalid(password)) {
                result.put("code", 400);
                result.put("msg", "密码不能为空且长度不少于6位");
                return result;
            }
            if (AuthUtil.isCaptchaEmpty(captcha)) {
                result.put("code", 400);
                result.put("msg", "请输入6位数字验证码");
                return result;
            }

            // 2. 验证码有效性校验
            String cacheCaptcha = AuthUtil.getCaptcha(phone);
            if (cacheCaptcha == null) {
                result.put("code", 400);
                result.put("msg", "验证码已过期或未获取");
                return result;
            }
            if (!cacheCaptcha.equals(captcha.trim())) {
                result.put("code", 400);
                result.put("msg", "验证码错误");
                return result;
            }

            // 3. 检查用户是否已注册（数据库查询）
            if (authUtil.userExists(phone)) {
                result.put("code", 400);
                result.put("msg", "该手机号已注册");
                return result;
            }

            // 4. 创建用户（写入数据库）& 清理验证码
            User user = authUtil.createUser(phone, password);
            AuthUtil.removeCaptcha(phone);

            result.put("code", 200);
            result.put("msg", "注册成功");
            result.put("data", user);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "注册失败：" + e.getMessage());
            e.printStackTrace(); // 调试用：打印异常栈
        }
        return result;
    }

    /**
     * 3. 密码登录
     */
    @PostMapping("/loginByPwd")
    public Map<String, Object> loginByPwd(
            @RequestParam String phone,
            @RequestParam String password) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 基础参数校验
            if (AuthUtil.isPhoneInvalid(phone)) {
                result.put("code", 400);
                result.put("msg", "手机号格式错误");
                return result;
            }
            if (password == null || password.trim().isEmpty()) {
                result.put("code", 400);
                result.put("msg", "密码不能为空");
                return result;
            }

            // 验证用户 & 密码（数据库查询）
            User user = authUtil.getUserByPhone(phone);
            if (user == null) {
                result.put("code", 400);
                result.put("msg", "用户不存在");
                return result;
            }
            if (!authUtil.checkPassword(user, password)) {
                result.put("code", 400);
                result.put("msg", "密码错误");
                return result;
            }

            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("data", user);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "登录失败：" + e.getMessage());
            e.printStackTrace(); // 调试用：打印异常栈
        }
        return result;
    }

    /**
     * 4. 验证码登录
     */
    @PostMapping("/loginByCaptcha")
    public Map<String, Object> loginByCaptcha(
            @RequestParam String phone,
            @RequestParam String captcha) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 1. 基础参数校验
            if (AuthUtil.isPhoneInvalid(phone)) {
                result.put("code", 400);
                result.put("msg", "手机号格式错误");
                return result;
            }
            if (AuthUtil.isCaptchaEmpty(captcha)) {
                result.put("code", 400);
                result.put("msg", "请输入6位数字验证码");
                return result;
            }

            // 2. 验证码有效性校验
            String cacheCaptcha = AuthUtil.getCaptcha(phone);
            if (cacheCaptcha == null) {
                result.put("code", 400);
                result.put("msg", "验证码已过期或未获取（请先获取验证码）");
                return result;
            }
            if (!cacheCaptcha.equals(captcha.trim())) {
                result.put("code", 400);
                result.put("msg", "验证码错误");
                return result;
            }

            // 3. 验证用户存在性（数据库查询）
            User user = authUtil.getUserByPhone(phone);
            if (user == null) {
                result.put("code", 400);
                result.put("msg", "用户不存在");
                return result;
            }

            // 4. 登录成功 & 清理验证码
            AuthUtil.removeCaptcha(phone);

            result.put("code", 200);
            result.put("msg", "登录成功");
            result.put("data", user);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", "登录失败：" + e.getMessage());
            e.printStackTrace(); // 调试用：打印异常栈
        }
        return result;
    }
}