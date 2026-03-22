package com.hw.supere.vo.system;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Description (针对新增系统用户时的查询对应商户列表)
 * @PackageName com.hw.vo.system
 * @Classname AreaVO
 * @Author hewen
 * @Date 2022/12/2 16:16
 */
@Data
public class AreaVO implements Serializable {

    private static final long serialVersionUID = 7620775188800199539L;

    /**
     * 区域名称
     */
    private String areaName;

    /**
     * 区域内所有用户
     */
    private List<UserAreaVO> userAreaList;

}
