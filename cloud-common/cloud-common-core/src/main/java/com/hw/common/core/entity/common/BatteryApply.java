package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_battery_apply")
public class BatteryApply implements Serializable {


    public static final int APPLY_CHANNEL_USER = 1;

    public static final int APPLY_CHANNEL_CHANNEL = 2;

    public static final int APPLY_CHANNEL_MERCHANTS = 3;


    public static final int NEW_USER_NO = 0;
    public static final int NEW_USER_YES = 1;

    public static final int STATUS_DEFAULT = 0;
    public static final int STATUS_PASS = 1;
    public static final int STATUS_REJECT = 2;

    public static final int RENT_STATUS_RENTING = 1;
    public static final int RENT_STATUS_RETURN = 2;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;


    @TableField(value = "merchants_name")
    private String merchantsName;

    /**
     * 申请编号
     */
    @TableField(value = "apply_no")
    private String applyNo;

    /**
     * 申请顺序
     */
    @TableField(value = "apply_order")
    private Integer applyOrder;

    @TableField(value = "user_name")
    private String userName;

    @TableField(value = "id_card")
    private String idCard;

    @TableField(value = "user_phone")
    private String userPhone;

    @TableField(value = "battery_brand")
    private String batteryBrand;

    @TableField(value = "is_new_user")
    private Integer isNewUser;

    @TableField(value = "is_new_merchants_user")
    private Integer isNewMerchantsUser;


    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "apply_date")
    private Date applyDate;

    /**
     * 续租日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @TableField(value = "renewal_date")
    private Date renewalDate;

    @TableField(value = "apply_channel")
    private Integer applyChannel;

    @TableField(value = "apply_user_id")
    private Long applyUserId;

    @TableField(value = "apply_name")
    private String applyName;

    @TableField(value = "channel_pk")
    private Long channelPk;

    //状态  0：待审核，1：审核通过，2：审核不通过
    @TableField(value = "status")
    private Integer status;

    //租用状态 1：租用中，2：已退租
    @TableField(value = "rent_status")
    private Integer rentStatus;

    //操作人
    @TableField(value = "operator_user_pk")
    private Long operatorUserPk;


    //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(value = "create_time")
    private Date createTime;

    //修改时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(value = "update_time")
    private Date updateTime;

    //修改时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(value = "audit_time")
    private Date auditTime;


}
