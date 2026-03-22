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
 * @author Administrator
 * @version 1.0.0
 * @Description 车型
 */
@Data
@TableName("t_vehicle_model")
public class VehicleModel implements Serializable {

    private static final long serialVersionUID = -12L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    // 车型用途 1是配送车/家用车 2 不是
    public static final Integer PURPOSE_YES = 1;
    public static final Integer PURPOSE_NO = 2;

    /**
     * 车型成色 1新车 2旧车
     */
    public static final Integer VEHICLE_STATUS_NEW = 1;
    public static final Integer VEHICLE_STATUS_OLD = 2;

    /**
     * 精选 1 是， 2 不是
     */
    public static final Integer EXQUISITE_YES = 1;
    public static final Integer EXQUISITE_NO = 2;

    /**
     * 用户 ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车行id（t_merchants）
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     * 车型名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 车型品牌id
     */
    @TableField(value = "brand_id")
    private Integer brandId;

    /**
     * 车型品牌
     */
    @TableField(value = "brand")
    private String brand;

    /**
     * 车型型号
     */
    @TableField(value = "model")
    private String model;

    /**
     * 图片链接
     */
    @TableField(value = "img")
    private String img;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 操作人
     */
    @TableField("operator_user")
    private Long operatorUser;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 车型用途 1 配送车， 2 不是配送车
     */
    @TableField("delivery_type")
    private Integer deliveryType;

    /**
     * 配送车精选 1 是， 2 不是
     */
    @TableField("delivery_exquisite")
    private Integer deliveryExquisite;

    /**
     * 车型用途 1 家用车， 2 不是家用车
     */
    @TableField("household_type")
    private Integer householdType;

    /**
     * 家用车精选 1 是， 2 不是
     */
    @TableField("household_exquisite")
    private Integer householdExquisite;

    /**
     * 车型成色 1新车 2旧车
     */
    @TableField("vehicle_status")
    private Integer vehicleStatus;

    /**
     * 折旧比例：该值≥0和≤100
     */
    @TableField("depreciation_rate")
    private BigDecimal depreciationRate;

    /**
     * 宣传视频
     */
    @TableField("video_url")
    private String videoUrl;

    /**
     * 车型描述
     */
    @TableField("model_desc")
    private String modelDesc;

    /**
     * 电池类型
     */
    @TableField("vehicle_battery_type")
    private Long vehicleBatteryType;

    /**
     * 续航里程,最多小数点后2位
     */
    @TableField("endurance_mileage")
    private BigDecimal enduranceMileage;

    /**
     * 电池容量,最多小数点后2位
     */
    @TableField("vehicle_battery_volume")
    private BigDecimal vehicleBatteryVolume;

    /**
     * 成本价
     */
    private Long costPrice;

    @TableField(exist = false)
    private String vehicleBatteryTypeName;

    @TableField(exist = false)
    private String brandName;
}
