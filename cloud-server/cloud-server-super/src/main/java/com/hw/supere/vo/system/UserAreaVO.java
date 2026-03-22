package com.hw.supere.vo.system;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description (区域用户VO)
 * @PackageName com.hw.vo.system
 * @Classname UserAreaVO
 * @Author hewen
 * @Date 2022/12/2 16:07
 */
@Data
public class UserAreaVO implements Serializable {

    private static final long serialVersionUID = -8750855576771944485L;

    private Long id;

    private String name;

}
