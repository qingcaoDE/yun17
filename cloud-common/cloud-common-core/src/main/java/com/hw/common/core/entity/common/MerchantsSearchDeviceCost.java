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
 * description: 寻车费用
 * author:dyx
 * date:2023/3/2 10:17
 **/
@Data
@TableName("t_merchants_search_device_cost")
public class MerchantsSearchDeviceCost implements Serializable {
    private static final long serialVersionUID = -4821587676903462308L;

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
     * 寻车费用
     */
    @TableField(value = "cost")
    private Long cost;

    /**
     * 寻电池费用
     */
    @TableField(value = "battery_cost")
    private Long batteryCost;

    /**
     * 创建人
     */
    @TableField(value = "create_user")
    private Long createUser;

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
}
