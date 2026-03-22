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

@Data
@TableName("t_device")
public class Device implements Serializable {

    // 状态：1：可用，2：删除，3：报废，4：丢失，5：扣押， 6：冻结 7 出售 8 出租 9 分期购
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;
    public static final int STATUS_SCRAP = 3;
    public static final int STATUS_LOST = 4;
    public static final int STATUS_IMPOUND = 5;
    public static final int STATUS_FREEZE = 6;

    public static final int STATUS_SELL = 7;

    public static final int STATUS_LEASE = 8;

    public static final int STATUS_F_SELL = 9;

    //车辆设备状态
    public static final int DEVICE_ON = 1;
    public static final int DEVICE_CLOSE = 2;
    //车辆状态
    public static final int DEVICE_UN_USE = 0;
    public static final int DEVICE_USED = 1;
    public static final int DEVICE_LOCK = 2;


    //车辆控制级别
    public static final int CONTRL_COMMON = 3;//通用级别
    public static final int CONTRL_MERCHANTS = 2;//商户控制级别
    public static final int CONTRL_MANAGER = 1;//管理员控制级别

    /**
     * 不限速
     */
    public static final int SPEED_LIMIT_STATUS_NO = 0;

    /**
     * 限速
     */
    public static final int SPEED_LIMIT_STATUS_YES = 1;

    /**
     * 1 上报交通，2 不上报
     */
    public static final Integer TRAFFIC_YES = 1;
    public static final Integer TRAFFIC_NO = 2;

    /**
     * 是否闲置锁车 1是 2否
     */
    public static final Integer UNUSED_LOCK_YES = 1;
    public static final Integer UNUSED_LOCK_NO = 2;

    private static final long serialVersionUID = 2960196102415283980L;

    @TableId(value = "device_pk", type = IdType.AUTO)
    private Long devicePk;

    //车辆编号
    @TableField(value = "device_sn")
    private String deviceSn;

    /**
     * 车行
     */
    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**
     * 车型
     */
    @TableField(value = "vehicle_model_pk")
    private Long vehicleModelPk;

    @TableField(value = "user_group_pk")
    private Long userGroupPk;

    //站点 t_vehicle_site id
    @TableField(value = "site_id")
    private Long siteId;

    @TableField(value = "imei")
    private String imei;

    /**
     * 此字段暂时废弃，不做关联
     */
    @TableField("equipment_pk")
    private Long equipmentPk;

    //通信类型 1：九来、2：康凯斯、3：万位、4：泰比特、5：影卫、6：德威
    @TableField("communication_type")
    private Integer communicationType;

    /**
     * 状态：1：可用，2：删除，3：报废，4：丢失，5：扣押 6、冻结 7、出售 8、出租 9、以租代购中
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 使用状态 0 未使用 1 使用中 2 lock
     */
    @TableField(value = "use_status")
    private Integer useStatus;

    /**
     * 车牌号
     */
    @TableField(value = "plate_sn")
    private String plateSn;
    /**
     * 车架号
     */
    @TableField(value = "frame_sn")
    private String frameSn;

    @TableField(value = "longitude")
    private String longitude;

    @TableField(value = "latitude")
    private String latitude;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 最后在线时间
     */
    @TableField(value = "online_least_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date onlineLeastTime;

    /**
     * 开关锁状态 1开 2关
     */
    @TableField(value = "eq_status")
    private Integer eqStatus;

    /**
     * gps定位时间
     */
    @TableField(value = "gps_update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date gpsUpdateTime;


    /**
     * gps定位变化最近时间
     */
    @TableField(value = "gps_change_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date gpsChangeTime;

    @TableField(value = "remark")
    private String remark;

    /**
     * 车辆总里程
     */
    @TableField(value = "total_mileage")
    private BigDecimal totalMileage;

    /**
     * 二维码地址
     */
    @TableField(value = "qr_url")
    private String qrUrl;

    /**
     * 持有人
     */
    @TableField(value = "holder_id")
    private Long holderId;

    /**
     * 持有时间
     */
    @TableField(value = "holder_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date holderTime;

    /**
     * 速度限制状态
     */
    @TableField(value = "speed_limit_status")
    private Integer speedLimitStatus;


    /**
     * 当前控制级别  3 默认  2商户级别 1管理员级别
     */
    @TableField(value = "cur_ctl_level")
    private Integer curCtlLevel;

    /**
     * 车辆序号
     */
    @TableField("serial_no")
    private Integer serialNo;

    /**
     * sim卡号,iccid号
     */
    @TableField(value = "sim_num")
    private String simNum;

    /**
     * 保险单号
     */
    @TableField(value = "insurance_no")
    private String insuranceNo;

    /**
     * 激活时间
     */
    @TableField(value = "active_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date activeTime;

    /**
     * 1 上报交通，2 不上报
     */
    @TableField("traffic_status")
    private Integer trafficStatus;

    /**
     * 是否闲置锁车 1是 2否
     */
    @TableField("unused_lock")
    private Integer unusedLock;

    /**
     * 成本价
     */
    private Long costPrice;
}
