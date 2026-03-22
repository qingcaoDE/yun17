package com.hw.common.core.entity.common;

public enum RoleTypeEnum {
    //类型  0：超级管理员，1：运营管理员，2；运营人员，3：财务人员，10:车行管理员

    Dealership(10,"车行管理员");

    int code;
    String name;

    RoleTypeEnum(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
