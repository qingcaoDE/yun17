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
 * description: 商户套餐免押条件
 * author:dyx
 * date:2023/3/2 10:17
 **/
@Data
@TableName("t_merchants_no_deposit_condition")
public class MerchantsNoDepositCondition implements Serializable {



    //1 租车 2 电池
    public static final int TYPE_DEVICE = Coupon.TYPE_DEVICE;
    public static final int TYPE_BATTERY = Coupon.TYPE_BATTERY;


    private static final long serialVersionUID = -4821587676903462308L;

    /**
     * 免押
     */
    public static final Integer TYPE_NO_NEED_DEPOSIT = 0;

    /**
     * 不免押
     */
    public static final Integer TYPE_NEED_DEPOSIT = 1;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户id
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     * 套餐类型,1：长租，2：短租，3：分期购，4：全款购
     */
    @TableField(value = "package_type")
    private Integer packageType;

    /**
     * 是否免押，0免押，1不免押
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 适用类型，1：支付宝，2：微信
     */
    @TableField(value = "type")
    private Integer type;

    /**
     * 免押值
     */
    @TableField(value = "score")
    private Integer score;

    /**
     * 更新人
     */
    @TableField(value = "update_user")
    private Long updateUser;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 使用类型 1 车辆 2 电池
     */
    @TableField(value = "use_type")
    private Integer useType;

}
