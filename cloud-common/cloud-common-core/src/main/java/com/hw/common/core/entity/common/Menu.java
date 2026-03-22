package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName Menu
 * @Description 菜单信息
 */
@Data
@TableName("system_menu")
public class Menu implements Serializable {

    private static final long serialVersionUID = 7187628714679791771L;

    //状态
    public static final int STATUS_OK = 1;

    //等级， 1：管理端，2：车行端
    public static final int LEVEL_DEALERSHIP = 2;

    /**
     * 平台类型 车行端
     */
    public static final int PLATFORM_TYPE_MERCHANTS = 0;

    /**
     * 平台类型 超管端
     */
    public static final int PLATFORM_TYPE_SUPER = 1;

    /**
     * 类型  0：目录
     */
    public static final int TYPE_CATALOGUE = 1;

    /**
     * 类型   1：菜单
     */
    public static final int TYPE_MENU = 1;

    /**
     * 类型   5：按钮
     */
    public static final int TYPE_BUTTON = 1;


    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 类型  0：目录   1：菜单   5：按钮
     */
    @TableField("type")
    private Integer type;

    /**
     * 名称
     */
    @TableField("name")
    private String name;

    /**
     * 请求路径
     */
    @TableField("path")
    private String path;

    /**
     * 权限标识
     */
    @TableField("permission")
    private String permission;

    /**
     * 菜单级联
     */
    @TableField("menu_cascade")
    private String menuCascade;

    /**
     * 父级id
     */
    @TableField("parent_id")
    private Long parentId;

    /**
     * 等级 1：管理端，2：车行端
     */
    @TableField("level")
    private Integer level;


    /**
     * 状态 0：禁用   1：正常
     */
    @TableField("status")
    private Integer status;

    /**
     * 排序
     */
    @TableField("order_by")
    private Integer orderBy;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 平台类型 0 车行端 1超管，默认车行端
     */
    @TableField("platform_type")
    private Integer platformType;

    /**
     * keepAlive
     */
    @TableField("keepAlive")
    private String keepAlive;

    /**
     * 图标
     */
    @TableField("icon")
    private String icon;

    /**
     * 等级
     */
    @TableField("level_num")
    private String levelNum;

    /**
     * 创建人
     */
    @TableField("create_user")
    private String createUser;


    /**
     * 修改人
     */
    @TableField("update_user")
    private String updateUser;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(exist = false)
    private Long authUser;

    @TableField(exist = false)
    private String childNum;

    /** 子菜单 */
    private transient List<Menu> children = new ArrayList<>();

}
