package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author Administrator
 * @version 1.0.0
 * @Description 车辆站点
 */
@Data
@TableName("t_vehicle_site")
public class VehicleSite implements Serializable {

    private static final long serialVersionUID = -81L;

    //    0 服务站 1 修车店 2 渠道
    public static final Integer SERVICE_TYPE_SERVER = 0;

    public static final Integer SERVICE_TYPE_REPAIR = 1;

    public static final Integer SERVICE_TYPE_CHANNEL = 2;

    public static final Integer SHARE_PROFIT_TYPE_ONE = 1;
    public static final Integer SHARE_PROFIT_TYPE_MANY = 2;


    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    /**
     * 站点用途-关
     */
    public static final Integer POINT_CLOSE = 0;

    /**
     * 站点用途-开
     */
    public static final Integer POINT_OPEN = 1;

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
     * 服务站，0：关闭，1：打开
     */
    @TableField("serve_site_open")
    private Integer serveSiteOpen;

    /**
     * 取车点，0：关闭，1：打开
     */
    @TableField("fetch_point_open")
    private Integer fetchPointOpen;

    /**
     * 还车点，0：关闭，1：打开
     */
    @TableField("return_point_open")
    private Integer returnPointOpen;

    /**
     * 修车点，0：关闭，1：打开
     */
    @TableField("repair_point_open")
    private Integer repairPointOpen;

    /**
     * 仓库，0：关闭，1：打开
     */
    @TableField("warehouse_point_open")
    private Integer warehousePointOpen;

    /**
     * 站点名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 省份/地区
     */
    @TableField(value = "province")
    private String province;

    /**
     * 市
     */
    @TableField(value = "city")
    private String city;

    /**
     * 区
     */
    @TableField(value = "district")
    private String district;

    /**
     * 站点地址
     */
    @TableField(value = "address")
    private String address;

    /**
     * 经度
     */
    @TableField(value = "longitude")
    private Double longitude;

    /**
     * 纬度
     */
    @TableField(value = "latitude")
    private Double latitude;

    /**
     * 联系人
     */
    @TableField(value = "contact")
    private String contact;

    /**
     * 联系电话
     */
    @TableField(value = "phone")
    private String phone;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 营业开始时间
     */
    @TableField(value = "business_start")
    private String businessStart;

    /**
     * 营业截至时间
     */
    @TableField(value = "business_end")
    private String businessEnd;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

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
     * 容量
     */
    @TableField("capacity")
    private Long capacity;


    /**
     * 服务类型 0 服务站 1 修车店 2 渠道
     */
    @TableField("service_type")
    private Integer serviceType;

    /**
     * 图片
     */
    @TableField("img_file")
    private String imgFile;

    /**
     * 关联渠道
     */
    @TableField("channel_id")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long channelId;

    /**
     * 关联渠道站点id
     */
    @TableField("channel_site_id")
    private Long channelSiteId;

    /**
     * 取车佣金
     */
    @TableField("fetch_bicycle_commission")
    private Integer fetchBicycleCommission;

    /**
     * 还车佣金
     */
    @TableField("return_bicycle_commission")
    private Integer returnBicycleCommission;

    /**
     * 分润方式，1次,2多次
     */
    @TableField("share_profit_type")
    private Integer shareProfitType;
}
