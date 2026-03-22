package com.hw.common.core.constants;

/**
 * 删除常量
 *
 * @author dingshijun
 * @date 2022-04-26
 */
public enum DeleteFlag {
    HAVE_DELETED("0", "已删除"),
    UN_DELETE("1", "未删除");

    private String key;
    private String desc;

    DeleteFlag(String key, String desc) {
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
