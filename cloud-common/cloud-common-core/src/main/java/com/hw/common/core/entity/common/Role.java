package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @ProjectName Role
 * @Description 角色信息
 */
@Data
@TableName("system_role")
public class Role implements Serializable {


    private static final long serialVersionUID = -4352868070794165001L;

    //类型  0：超级管理员，1：运营管理员，2；运营人员，3：财务人员，10:车行管理员 11、车行主账号
    public static final int TYPE_VEHICLE_SHOP = 10;

    /**
     * 车行主账号
     */
    public static final int TYPE_VEHICLE_SHOP_MASTER = 11;

    //状态
    public static final int STATUS_OK = 1;

    /**
     * 主键id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 类型  0：超级管理员，1：运营管理员，2；运营人员，3：财务人员，10:车行管理员
     */
    @TableField("type")
    private Integer type;

    /**
     * 名称
     */
    @TableField("name")
    private String name;
    /**
     * 简称
     */
    @TableField("short_name")
    private String shortName;
    /**
     * 状态       0：不可用，1：可用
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
     * 创建人
     */
    @TableField("create_user")
    private Long createUser;

    /**
     * 修改人
     */
    @TableField("update_user")
    private Long updateUser;
    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
    /**
     *
     */
    @TableField("platform_type")
    private Integer platformType;

    /**
     * 商户id
     */
    @TableField("merchants_id")
    private Long merchantsId;

    /**
     * 商户名称
     */
    @TableField("merchants_name")
    private String merchantsName;

    @TableField(exist = false)
    private Long authUser;

}

