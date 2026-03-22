package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * description:
 * author:dyx
 * date:2023/1/17 16:17
 **/
@Data
@TableName("t_device_sn")
public class DeviceSn {

    /**
     * 状态0，未使用，1使用
     */
    public static final Integer UN_USE = 0;
    public static final Integer USE = 1;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("device_sn")
    private String deviceSn;

    @TableField("status")
    private Integer status;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;
}
