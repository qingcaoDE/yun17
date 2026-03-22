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
 * description: 闲置报警天数记录
 * author:dyx
 * date:2023/3/2 10:17
 **/
@Data
@TableName("t_merchants_unused_alarm_record")
public class MerchantsUnusedAlarmRecord implements Serializable {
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
     * 车辆主键
     */
    @TableField(value = "device_pk")
    private Long devicePk;

    /**
     * 闲置天数
     */
    @TableField(value = "days")
    private Integer days;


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
     * 已读用户id
     */
    @TableField(value = "has_read_user_pks")
    private String hasReadUserPks;
}
