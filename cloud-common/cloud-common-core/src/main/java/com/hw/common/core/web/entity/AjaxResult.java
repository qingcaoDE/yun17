package com.hw.common.core.web.entity;


import com.hw.common.core.constants.HttpConstants;

import java.io.Serializable;

/**
 * @Description (返回结果实体类 拥有具体对象类型 方便服务之前调用)
 * @PackageName com.hw.entity
 * @Classname Result
 * @Author hewen
 * @Date 2022/11/22 15:44
 */
public class AjaxResult<T> implements Serializable {

    private static final long serialVersionUID = -6681857752984028217L;

    /**
     * 是否成功
     */
    private boolean success;

    /**
     * 返回码
     */
    private Integer code;

    /**
     * 返回消息
     */
    private String message;

    /**
     * 返回数据
     */
    private T data;

    public AjaxResult(boolean success, Integer code, String message, T data) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public AjaxResult(boolean success, Integer code, String message) {
        this.success = success;
        this.code = code;
        this.message = message;
    }

    public AjaxResult() {
        this.success = true;
        this.code = HttpConstants.HTTP_RES_CODE_200.getKey();
        this.message = HttpConstants.HTTP_RES_CODE_200.getDesc();
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public static <T> AjaxResult<T> success() {
        return restResult(true, null, HttpConstants.HTTP_RES_CODE_200.getKey(), HttpConstants.HTTP_RES_CODE_200.getDesc());
    }

    public static <T> AjaxResult<T> success(String message) {
        return restResult(true, null, HttpConstants.HTTP_RES_CODE_200.getKey(), message);
    }

    public static <T> AjaxResult<T> success(T data) {
        return restResult(true, data, HttpConstants.HTTP_RES_CODE_200.getKey(), HttpConstants.HTTP_RES_CODE_200.getDesc());
    }

    public static <T> AjaxResult<T> success(String message, T data) {
        return restResult(true, data, HttpConstants.HTTP_RES_CODE_200.getKey(), message);
    }

    public static <T> AjaxResult<T> error() {
        return restResult(false, null, HttpConstants.HTTP_RES_CODE_500.getKey(), HttpConstants.HTTP_RES_CODE_500.getDesc());
    }

    public static <T> AjaxResult<T> error(String message) {
        return restResult(false, null, HttpConstants.HTTP_RES_CODE_500.getKey(), message);
    }

    public static <T> AjaxResult<T> error(Integer code, String message) {
        return restResult(false, null, code, message);
    }

    public static <T> AjaxResult<T> error(Integer code, String message, T data) {
        return restResult(false, data, code, message);
    }

    public static <T> AjaxResult<T> error(HttpConstants statusCode) {
        return restResult(false, null, statusCode.getKey(), statusCode.getDesc());
    }

    private static <T> AjaxResult<T> restResult(boolean success, T data, int code, String msg) {
        AjaxResult<T> result = new AjaxResult<>();
        result.setSuccess(success);
        result.setCode(code);
        result.setData(data);
        result.setMessage(msg);
        return result;
    }

}
