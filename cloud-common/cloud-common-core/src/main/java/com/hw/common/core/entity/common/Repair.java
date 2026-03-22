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
 * 维修记录(Repair)表实体类
 *
 * @author caineng
 * @since 2022-06-26 11:37:15
 */
@Data
@TableName("t_repair")
public class Repair implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;


    @TableId(value = "repair_pk", type = IdType.AUTO)
    private Long repairPk;

    @TableField(value = "merchants_id")
    private Long merchantsId;

    @TableField(value = "device_pk")
    private Long devicePk;


    @TableField(value = "user_pk")
    private Long userPk;


    @TableField(value = "company_pk")
    private Long companyPk;


    //由于describe为mysql关键字，所以使用content作为字段
    @TableField(value = "content")
    private String content;


    @TableField(value = "pic_pks")
    private String picPks;


    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "status")
    private Integer status;

    @TableField(value = "operate_user")
    private Long operateUser;

    /**
     * 车辆总里程
     */
    @TableField(value = "total_mileage")
    private BigDecimal totalMileage;

    /**
     * 维修开始时间
     */
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;


    /**
     * 维修结束时间
     */
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;


}

