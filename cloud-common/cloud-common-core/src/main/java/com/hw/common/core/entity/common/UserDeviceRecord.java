package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_user_device_record")
public class UserDeviceRecord {

    //    0 默认 1 使用/占有 2 归还  4 锁定  5 超时未支付  6 冻结 7 强制解绑
    public static final int USE_STATUS_DEF = 0;
    public static final int USE_STATUS_USE = 1;
    public static final int USE_STATUS_REVERT = 2;
    public static final int USE_STATUS_WAIT_PAY = 3;
    public static final int USE_STATUS_LOCK = 4;
    public static final int USE_STATUS_ORDER_TIME_OUT_REVERT = 5;
    public static final int USE_STATUS_FREEZE = 6;

    public static final int USE_STATUS_UNBIND = 7;


    /**
     * 0 未支付 1 租用中 2 已还车 3 购买 4 分期 5 失效 6冻结
     */
    public static final int DEVICE_STATUS_WAIT_PAY = 0;
    public static final int DEVICE_STATUS_RENTING = 1;
    public static final int DEVICE_STATUS_REVERT = 2;
    public static final int DEVICE_STATUS_BUY = 3;
    public static final int DEVICE_STATUS_BUY_INSTALMENT = 4;
    public static final int DEVICE_STATUS_TIME_OUT = 5;
    public static final int DEVICE_STATUS_FREEZE = 6;

    /**
     * 还车类型
     */
    public static final int DEVICE_NORMAL_RETURN = 1;//正常还车
    public static final int DEVICE_FORE_RETURN = 2;//强制解绑还车

    @TableId(value = "device_record_pk", type = IdType.AUTO)
    private Long deviceRecordPk;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "device_pk")
    private Long devicePk;


    @TableField(value = "device_sn")
    private String deviceSn;

    @TableField(value = "use_start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date useStartTime;

    @TableField(value = "use_end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date useEndTime;

    // 0 默认 1 使用/占有 2 归还  4 锁定  5 超时未支付  6 冻结
    @TableField(value = "use_status")
    private Integer useStatus;

    @TableField(value = "use_feedback")
    private String useFeedback;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(value = "package_pk")
    private Long packagePk;

    @TableField(value = "order_pk")
    private Long orderPk;

    @TableField(value = "rider_id")
    private Long riderId;

    @TableField(value = "return_type")
    private Integer returnType;

    @TableField(value = "holder_id")
    private Long holderId;

    /**
     * 0 未支付 1 租用中 2 已还车 3 购买 4 分期 5 失效
     */
    @TableField(exist = false)
    private Integer deviceStatus;


}
