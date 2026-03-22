package com.hw.common.core.enums.device;

/**
 * @Description (车辆状态枚举)
 * @PackageName com.hw.core.enums.device
 * @Classname DeviceStatusEnum
 * @Author hewen
 * @Date 2023/3/21 16:09
 */
public enum DeviceStatusEnum {

    //状态：1：可用，2：删除，3：报废，4：丢失，5：扣押 6、冻结 7、出售 8、出租 9、以租代购中
    ONE(1, "可用"),
    TOW(2, "删除"),
    THREE(3, "报废"),
    FOUR(4, "丢失"),
    FIVE(5, "扣押"),
    SIX(6, "冻结"),
    SEVEN(7, "出售"),
    EIGHT(8, "出租"),
    NINE(9, "以租代购中"),

    END(Integer.MAX_VALUE, "");

    private final Integer code;

    private final String name;

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    DeviceStatusEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    public static DeviceStatusEnum getMerchantsType(Integer code) {
        for (DeviceStatusEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele;
            }
        }
        return null;
    }

    public static String getName(Integer code) {
        for (DeviceStatusEnum ele : values()) {
            if (ele.getCode().equals(code)) {
                return ele.getName();
            }
        }
        return null;
    }

}
