package com.hw.common.core.constants;

/**
 * 系统常量
 *
 * @author dingshijun
 * @date 2022-06-01
 **/
public enum SysConstants {

    WEB_LOGIN("1", "后台登录"),
    APPLET_LOGIN("2", "小程序登录");

    private String key;
    private String desc;

    SysConstants(String key, String desc) {
        this.desc = desc;
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

}
