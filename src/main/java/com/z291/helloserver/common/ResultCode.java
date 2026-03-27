package com.z291.helloserver.common;

/**
 * 全局业务状态码枚举类
 * 基础状态码+权限相关状态码
 */
public enum ResultCode {
    // 基础状态码
    SUCCESS(200, "操作成功"),
    ERROR(500, "系统繁忙,请稍后再试"),
    TOKEN_INVALID(401, "登录凭证已缺失或过期,请重新登录"),
    USER_HAS_EXISTED(4001, "用户名已注册"),
    USER_NOT_EXIST(4002, "用户不存在"),
    PASSWORD_ERROR(4003, "账号或密码错误");

    private final Integer code;
    private final String msg;

    // 构造方法
    ResultCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    // Getter方法
    public String getMsg() {
        return msg;
    }

    public Integer getCode() {
        return code;
    }
}