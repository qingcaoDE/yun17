package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.hw.common.core.vo.user.UserOrderInstalmentVo;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;


/**
 * (ReturnDevicer)
 *
 * @author caineng
 * @since 2022-05-24 19:20:06
 */
@Data
@TableName("t_return_device")
public class ReturnDevice implements Serializable {


    //1 租车 2 电池
    public static final int TYPE_DEVICE = PackageInfo.TYPE_DEVICE;
    public static final int TYPE_BATTERY = PackageInfo.TYPE_BATTERY;

    private static final long serialVersionUID = -15L;


    public static final int RETURN_TYPE_USER = 0;

    public static final int RETURN_TYPE_ADMIN = 1;

    public static final int RETURN_TYPE_SYSTEM = 2;

    public static final int TYPE_RENT = 1;

    public static final int TYPE_BUY = 2;

    public static final int STATUS_APPLY = 0; //待申请

    public static final int STATUS_PASS = 1;  //审核通过

    public static final int STATUS_REJECT = 2; //审核不通过

    public static final int STATUS_CANCEL = 3; //取消


    public static final int PAY_DEF = 0;

    public static final int PAY_SUCCESS = 1;

    // 是否有寻车费，0否，1是
    public static final Integer IS_FIND_NO = 0;
    public static final Integer IS_FIND_YES = 1;

    public static final int FREE_STATUS_NO = 0;
    public static final int FREE_STATUS_YES = 1;

    // 1有损耗，2无损耗
    public static final int HAS_LOSS_YES = 1;
    public static final int HAS_LOSS_NO = 2;

    @TableId(value = "return_pk", type = IdType.AUTO)
    private Long returnPk;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "device_pk")
    private Long devicePk;


    @TableField(value = "type")
    private Integer type;

    //用车记录id
    @TableField(value = "device_record_pk")
    private Long deviceRecordPk;

    /**
     * 申请时间
     */
    @TableField(value = "apply_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date applyTime;

    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    //状态，0：待处理，1：通过，2：不通过(没有用)
    @TableField(value = "status")
    private Integer status;


    //1有损耗，2无损耗
    @TableField(value = "has_loss")
    private Integer hasLoss;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 审核时间
     */
    @TableField(value = "audit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    @TableField(value = "operation_pk")
    private Long operationPk;

    @TableField(value = "address")
    private String address;


    @TableField(value = "site_id")
    private Long siteId;


    @TableField(value = "return_type")
    private Integer returnType;


    /**
     * 车辆编号 设备号
     */
    private transient String deviceSn;

    private transient String siteName;

    private transient String siteContact;

    private transient String sitePhone;

    private transient Integer paymentType;

    private transient Long depositAmount;


    /**
     * 已交押金
     */
    private transient String depositAmountStr;

    private transient String payType;

    private transient Integer orderAmount;

    /**
     * 用车时图片
     */
    private transient List<String> usedPics;

    /**
     * 还车时图片
     */
    private transient List<String> returnPics;

    /**
     * 用户名称
     */
    private transient String userName;

    /**
     * 损耗费
     */
    private transient Long lossMoney;


    /**
     * 损耗金额
     */
    private transient String lossMoneyStr;

    /**
     * 逾期天数
     */
    @TableField(exist = false)
    private Integer overDays;

    /**
     * 代付租金
     */
    @TableField(exist = false)
    private Integer unPayMoney;

    /**
     * 累计代交
     */
    @TableField(exist = false)
    private Integer totalUnPayMoney;

    /**
     * 套餐类型
     */
    @TableField(exist = false)
    private Integer packageType;

    /**
     * 周期
     */
    @TableField(exist = false)
    private Integer period;

    /**
     * 每期费用
     */
    @TableField(exist = false)
    private Long onePrice;

    /**
     * 分期总金额
     */
    @TableField(exist = false)
    private Long allPrice;


    /**
     * 套餐周期费用
     */
//    @TableField
//    private Integer packagePeriodFee;

    /**
     * 用户开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private transient Date startDeviceTime;

    /**
     * 用户结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private transient Date endDeviceTime;


    /**
     * 租金
     */
    private transient Long rentMoney;


    /**
     * 已产生租金
     */
    private transient String rentMoneyStr;

    /**
     * 逾期费用
     */
    private transient String arrearsMoneyStr;

    /**
     * 逾期
     */
    @TableField(exist = false)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date lastPaySuccessDate;


    /**
     * 分期数量
     */
    @TableField(exist = false)
    private Long allInstalmentCount;

    /**
     * 成功支付期数
     */
    @TableField(exist = false)
    private Long successInstalmentCount;

    @TableField(exist = false)
    private Integer priceModel;

    /**
     * 已交费用
     */
    @TableField(exist = false)
    private Long costMoney;


    @TableField(exist = false)
    private String costMoneyStr;

    /**
     * 已交费用
     */
    @TableField(exist = false)
    private String userPhone;


    /**
     * 返还租金
     */
    @TableField(exist = false)
    private Long returnRentMoney;

    /**
     * 已交租金
     */
    @TableField(exist = false)
    private String returnRentMoneyStr;

    /**
     * 支付状态 0:'未支付',1:'已支付'
     */
    @TableField(value = "pay_status")
    private Integer payStatus;

    @TableField(value = "rent")
    private Long rent;

    @TableField(value = "loss")
    private Long loss;

    @TableField(value = "arrears")
    private Long arrears;

    @TableField(value = "return_rent")
    private Long returnRent;

    @TableField(value = "deposit")
    private Long deposit;

    @TableField(value = "find")
    private Long find;

    @TableField(value = "out_day")
    private Long outDay;

    /**
     * 计算还车费用时租用天数
     */
    @TableField(value = "rent_days")
    private Integer rentDays;


    @TableField(exist = false)
    private Integer returnStatus;


    @TableField(exist = false)
    private Long needPayMoney;

    @TableField(exist = false)
    private String needPayMoneyStr;

    @TableField("reason")
    private String reason;

    @TableField(exist = false)
    private List<UserOrderInstalmentVo> userOrderInstalmentVoList;


    @TableField(value = "order_pk")
    private Long orderPk;

    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField("use_type")
    private Integer useType;

    /**
     * 是否免租金，0不免，1免
     */
    @TableField("free_status")
    private Integer freeStatus;
}

