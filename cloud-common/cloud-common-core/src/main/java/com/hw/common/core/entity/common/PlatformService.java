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
 * 平台服务管理表(PlatformService)表实体类
 *
 * @author caineng
 * @since 2022-06-15 20:06:52
 */
@Data
@TableName("t_platform_service")
public class PlatformService implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    public static final int FIRST_YEAR_FREE_YES = 1;

    public static final int FIRST_YEAR_FREE_NO = 0;

    /**
     * 操作类型-上线
     */
    public static final Integer ONLINE = 1;

    /**
     * 操作类型-下线
     */
    public static final Integer OFFLINE = 0;

    /**
     * 是否必选-是
     */
    public static final Integer IS_NEED_YES = 1;

    /**
     * 是否必选-否
     */
    public static final Integer IS_NEED_NO = 0;

    //1 租车
    public static final Integer TYPE_DEVICE = 1;

    //2 电池
    public static final Integer TYPE_BATTERY = 2;

    //是否首期免费 1、免费
    public static final Integer FIRST_FREE_YES = 1;

    //是否首期免费 0、不免费
    public static final Integer FIRST_FREE_NO = 0;

    //是否周期循环服务 1、是
    public static final Integer CYCLIC_CYCLE_YES = 1;

    //是否周期循环服务 0、否
    public static final Integer CYCLIC_CYCLE_NO = 0;

    @TableId(value = "platform_service_pk", type = IdType.AUTO)
    private Long platformServicePk;

    //车行id（t_merchants）
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //适用群体 t_user_group id
    @TableField(value = "group_id")
    private Long groupId;

    //服务名称
    @TableField(value = "service_name")
    private String serviceName;

    //服务时长
    @TableField(value = "guarantee_duration")
    private Integer guaranteeDuration;

    //服务价格 分
    @TableField(value = "service_price")
    private Integer servicePrice;

    //套餐类型 1:短租，2：长租
    @TableField(value = "package_type")
    private Integer packageType;

    //是否必选，1是0否
    @TableField(value = "is_need")
    private Integer isNeed;

    //是否首年免费
    @TableField(value = "first_year_free")
    private Integer firstYearFree;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "create_user")
    private Long createUser;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(value = "update_user")
    private Long updateUser;

    //状态  0：不可用，1：正常，2：删除
    @TableField(value = "status")
    private Integer status;

    //服务内容
    @TableField(value = "content")
    private String content;

    @TableField(exist = false)
    private String userGroupName;//适用群体名称

    @TableField(exist = false)
    private String merchantsName;

    /**
     * 创建人
     */
    @TableField(exist = false)
    private String createUserName;

    /**
     * 上下架 0下架 1、上架 默认上架
     */
    private Integer online;

    /**
     * 适用套餐id集合
     */
    @TableField(value = "package_pks")
    private String packagePks;

    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField(value = "use_type")
    private Integer useType;

    /**
     * 是否首期免费 0、不免费 1、免费
     */
    @TableField(value = "first_free")
    private Integer firstFree;

    /**
     * 是否周期循环服务 0、否 1、是
     */
    @TableField(value = "cyclic_cycle")
    private Integer cyclicCycle;
}

