package com.hw.common.core.web.entity;

import com.hw.common.core.constants.HttpConstants;

import java.util.HashMap;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName Response
 * @Description 
 * @createTime 2021/4/3 0003 19:27
 */
public class Response extends HashMap<String, Object> {

    private static final long serialVersionUID = -8713837118340960775L;

    /** 状态码 */
    public static final String CODE_TAG = "code";

    /**
     * 是否成功
     */
    public static final String SUCCESS = "success";

    /** 返回内容 */
    public static final String MSG_TAG = "message";

    /** 数据对象 */
    public static final String DATA_TAG = "data";

    /**
     * 初始化一个新创建的 MyResponse 对象，使其表示一个空消息。
     */
    public Response() {
    }

    public Boolean isSuccess() {
        return HttpConstants.HTTP_RES_CODE_200.getKey() == Integer.parseInt(super.get(CODE_TAG).toString());
    }


    /**
     * 初始化一个新创建的 MyResponse 对象
     *
     * @param code 状态码
     * @param msg 返回内容
     */
    public Response(int code, String msg) {
        super.put(CODE_TAG, code);
        super.put(MSG_TAG, msg);
    }

    /**
     * 初始化一个新创建的 MyResponse 对象
     *
     * @param code 状态码
     * @param msg 返回内容
     * @param data 数据对象
     */
    public Response(int code, String msg, Object data, boolean success) {
        super.put(CODE_TAG, code);
        this.put(SUCCESS, success);
        super.put(MSG_TAG, msg);
        if (data != null) {
            super.put(DATA_TAG, data);
        }
    }

    /**
     * 返回状态码
     * @return
     */
    public int getCode() {
        return (int) super.get(CODE_TAG);
    }


    /**
     * 返回消息
     * @return
     */
    public String getMsg() {
        return super.get(MSG_TAG).toString();
    }

    @Override
    public Response put(String key, Object value) {
        super.put(key, value);
        return this;
    }

    public String getMessage() {
        return super.get(MSG_TAG).toString();
    }

    public Object getData() {
        return super.get(DATA_TAG);
    }


    public Response failMessage(String message) {
        this.put("success", false);
        this.put("message", message);
        this.put("code", HttpConstants.HTTP_RES_CODE_500.getKey());
        return this;
    }

    public Response failMessage(Integer code, String message) {
        this.put("code", code);
        this.put("success", false);
        this.put("message", message);
        return this;
    }

    public Response successMessage(String message) {
        this.put("success", true);
        this.put("message", message);
        this.put("code", HttpConstants.HTTP_RES_CODE_200.getKey());
        return this;
    }

    public Response successMessage(Integer code, String message) {
        this.put("code", code);
        this.put("success", true);
        this.put("message", message);
        return this;
    }

    public Response successData(Object data) {
        this.put("success", true);
        this.put("data", data);
        this.put("code", HttpConstants.HTTP_RES_CODE_200.getKey());
        return this;
    }

    public Response successData(Integer code, Object data) {
        this.put("code", code);
        this.put("success", true);
        this.put("data", data);
        return this;
    }

    /**
     * 返回成功消息
     *
     * @return 成功消息
     */
    public static Response success() {
        return Response.success("操作成功");
    }

    /**
     * 返回成功数据
     * @return 成功消息
     */
    public static Response success(Object data) {
        return Response.success("操作成功", data);
    }

    /**
     * 返回成功消息
     * @param msg 返回内容
     * @return 成功消息
     */
    public static Response success(String msg) {
        return Response.success(msg, null);
    }

    /**
     * 返回成功消息
     * @param msg 返回内容
     * @param data 数据对象
     * @return 成功消息
     */
    public static Response success(String msg, Object data) {
        return new Response(HttpConstants.HTTP_RES_CODE_200.getKey(), msg, data, true);
    }

    /**
     * 返回错误消息
     * @return
     */
    public static Response error() {
        return Response.error("操作失败");
    }

    /**
     * 返回错误消息
     * @param msg 返回内容
     * @return 警告消息
     */
    public static Response error(String msg) {
        return Response.error(msg, null);
    }

    /**
     * 返回错误消息
     * @param msg 返回内容
     * @param data 数据对象
     * @return 警告消息
     */
    public static Response error(String msg, Object data) {
        return new Response(HttpConstants.HTTP_RES_CODE_500.getKey(), msg, data, false);
    }

    /**
     * 返回错误消息
     * @param code 状态码
     * @param msg 返回内容
     * @return 警告消息
     */
    public static Response error(int code, String msg) {
        return new Response(code, msg, null, false);
    }

    /**
     * 返回错误消息
     * @param code 状态码
     * @param msg 返回内容
     * @return 警告消息
     */
    public static Response error(int code, String msg, Object data) {
        return new Response(code, msg, data, false);
    }

}
