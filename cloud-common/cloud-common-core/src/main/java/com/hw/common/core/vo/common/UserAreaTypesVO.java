package com.hw.common.core.vo.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description (用户获取对象商户列表需求参数VO)
 * @PackageName com.hw.vo.system
 * @Classname UserAreaTypesVO
 * @Author hewen
 * @Date 2022/12/2 15:16
 */
@Data
public class UserAreaTypesVO implements Serializable {

    private static final long serialVersionUID = -1199398708203684374L;

    /**
     * 区域名称
     */
    private String areaName;

    /**
     * 区域类型 1、全国 2、省份 3、市区
     */
    private Integer areaType;

}
