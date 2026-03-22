package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 违章记录(TrafficViolation)
 *
 * @author caineng
 * @since 2022-12-10 14:34:46
 */
@Data
@TableName("t_traffic_violation")
public class TrafficViolation implements Serializable {


    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;


    public static final int PAY_STATUS_DEF = 0;
    public static final int PAY_STATUS_SUCCESS = 1;

    @TableId(value = "violation_id", type = IdType.ASSIGN_ID)
    private String violationId;

    //推送序列号
    @TableField(value = "serial_no")
    private String serialNo;

    //车牌号
    @TableField(value = "license_no")
    private String licenseNo;

    //平台商户编号
    @TableField(value = "platform_merchant_no")
    private String platformMerchantNo;

    //平台商户名称
    @TableField(value = "platform_merchant_name")
    private String platformMerchantName;

    //违章时间
    @TableField(value = "violation_time")
    private String violationTime;

    //原因
    @TableField(value = "violation_reason")
    private String violationReason;

    //地点
    @TableField(value = "violation_addr")
    private String violationAddr;

    //罚款
    @TableField(value = "amercement_amt")
    private BigDecimal amercementAmt;


    @TableField(value = "create_time")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @TableField(value = "violation_time_date")
    private Date violationTimeDate;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "order_pk")
    private Long orderPk;

    @TableField(value = "device_pk")
    private Long devicePk;

    @TableField(value = "device_record_pk")
    private Long deviceRecordPk;

    @TableField(value = "pay_status")
    private Integer payStatus;


    @TableField(value = "pay_amount")
    private Long payAmount;


    @TableField(value = "pay_type")
    private Integer payType;

    @TableField(value = "order_time_out")
    private Date orderTimeOut;

    @TableField(value = "trade_no")
    private String tradeNo;

    @TableField(value = "service_amount")
    private Long serviceAmount;


    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    @TableField(value = "update_time")
    private Date updateTime;


    @TableField("free_status")
    private Integer freeStatus;

}

