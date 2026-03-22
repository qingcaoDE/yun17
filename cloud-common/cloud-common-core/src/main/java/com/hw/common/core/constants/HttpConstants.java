package com.hw.common.core.constants;

/**
 * http常量
 *
 * @author dingshijun
 * @date 2022-06-06
 **/
public enum HttpConstants {

    HTTP_RES_CODE_200(200, "成功"),
    HTTP_RES_CODE_500(500, "失败");

    private Integer key;

    private String desc;

    private HttpConstants(Integer key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    public Integer getKey() {
        return key;
    }

    public void setKey(Integer key) {
        this.key = key;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
