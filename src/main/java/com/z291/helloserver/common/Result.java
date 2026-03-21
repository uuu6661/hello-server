package com.z291.helloserver.common;
/**
 * 泛型统一响应体
 * 所有接口统一返回该格式，适配前后端分离
 * @param <T> 响应数据泛型，支持任意数据类型
 */
public class Result<T> {
    // 响应信息
    private String msg;
    // 业务状态码
    private Integer code;
    // 响应数据（泛型）
    private T data;

    // 无参构造（必须）
    public Result() {
    }

    // 静态工厂方法：成功回调，携带返回数据
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMsg(ResultCode.SUCCESS.getMsg());
        result.setData(data);
        return result;
    }

    // 静态工厂方法：失败回调，传入自定义状态码
    public static <T> Result<T> error(ResultCode resultCode) {
        Result<T> result = new Result<>();
        result.setCode(resultCode.getCode());
        result.setMsg(resultCode.getMsg());
        result.setData(null);
        return result;
    }

    // Getter和Setter方法（全字段）
    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}