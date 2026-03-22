package com.hw.common.core.vo.merchants;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * description:
 * author:dyx
 * date:2023/4/25 16:02
 **/
@Data
public class MerchantsDeviceInventoryRecordVo {

    private Long id;

    private Long merchantsPk;

    // 车辆主键
    private Long devicePk;

    //车辆编号
    private String deviceSn;

    // 闲置天数
    private String days;

    /**
     * 车牌号
     */
    private String plateSn;
    /**
     * 车架号
     */
    private String frameSn;

    // 车型名称
    private String vehicleModelName;

    /**
     * 责任人
     */
    private String holderName;

    /**
     * 盘点人
     */
    private String inventoryName;

    /**
     * 审核人
     */
    private String auditName;

    private Long holderId;
    private Long inventoryUserId;
    private Long auditUserId;

    /**
     * 所在地
     */
    private String siteName;

    /**
     * 盘点状态 1、待盘点  2待重新盘点 3、丢失 4正常
     */
    private Integer inventoryStatus;

    /**
     * 审核状态 1、待审核  2通过 3、不通过
     */
    private Integer auditStatus;

    /**
     * 丢失原因
     */
    private String lossReason;

    /**
     * 拒绝原因
     */
    private String rejectReason;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 盘点时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date inventoryTime;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    /**
     * 视频地址
     */
    private String videoUrl;

    /**
     * 商户名称
     */
    private String merchantsName;
}
