package com.hw.supere.vo.system;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @Description (路由配置信息)
 * @PackageName com.hw.vo.system
 * @Classname RouterVo
 * @Author hewen
 * @Date 2023/1/13 16:02
 */
@Data
public class RouterVo implements Serializable {

    private static final long serialVersionUID = -4141672553886064864L;

    /**
     * 路由名字
     */
    private String name;

    /**
     * 设置该路由的图标
     */
    private String icon;

    /**
     * 路由地址
     */
    private String path;

    /**
     * 标识权限
     */
    private String permission;

    /**
     * 子路由
     */
    private List<RouterVo> children;


}
