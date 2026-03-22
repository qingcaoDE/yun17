package com.hw.common.core.enums.merchants;

/**
 * @Description (商户类型枚举)
 * @PackageName com.hw.enums.merchants
 * @Classname MerchantsTypeEnum
 * @Author hewen
 * @Date 2023/1/3 10:38
 */
public enum MerchantsTypeEnum {

    PLATFORM(0, "平台"),
    DIRECT(1, "直营账号"),
    AGENT(2, "代理商"),
    ORDINARY(3, "普通商户"),
    VEHICLE(10, "车辆厂家"),
    CENTRAL_CONTROL(11, "中控厂家"),

    RIDER(20, "骑手"),

    END(Integer.MAX_VALUE, "");

    private final Integer code;

    private final String name;

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    MerchantsTypeEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    public static MerchantsTypeEnum getMerchantsType(Integer code) {
        for (MerchantsTypeEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele;
            }
        }
        return null;
    }

    public static String getName(Integer code) {
        for (MerchantsTypeEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele.getName();
            }
        }
        return null;
    }

}
