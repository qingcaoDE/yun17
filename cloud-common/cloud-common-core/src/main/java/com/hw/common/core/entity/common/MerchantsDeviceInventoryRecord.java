package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;
import java.util.Date;

/**
 * @Description (鎻忚堪)
 * @PackageName com.hw.core.entity.merchants;
 * @Classname MerchantsDeviceInventoryRecord 
 * @Author dxy
 * @Date 2023-04-25 09:19 
 */
@Data
@TableName("t_merchants_device_inventory_record")
public class MerchantsDeviceInventoryRecord implements Serializable {

    private static final long serialVersionUID = 6888038057804189568L;

    /**
     * 盘点状态 1、待盘点  2待重新盘点 3、丢失 4正常
     */
    public static final Integer INVENTORY_STATUS_WAIT = 1;
    public static final Integer INVENTORY_STATUS_RENEW_WAIT = 2;
    public static final Integer INVENTORY_STATUS_LOSS = 3;
    public static final Integer INVENTORY_STATUS_NORMAL = 4;

    /**
     * 审核状态 1、待审核 2通过 3、不通过
     */
    public static final Integer AUDIT_STATUS_DEF = 1;
    public static final Integer AUDIT_STATUS_PASS = 2;
    public static final Integer AUDIT_STATUS_REJECT = 3;

    /**
     * 删除状态 1、删除  2正常
     */
    public static final Integer DELETED_YES = 1;
    public static final Integer DELETED_NO = 2;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户id
     */
    @TableField("merchants_pk")
    private Long merchantsPk;

    /**
     * 账号类型 1、直营账号  2代理商 3、普通商户 10 车辆厂家 11、中控厂家
     */
    @TableField("merchants_type")
    private Integer merchantsType;

    /**
     * 车辆id
     */
    @TableField("device_pk")
    private Long devicePk;

    /**
     * 报警天数
     */
    @TableField("day_level")
    private Integer dayLevel;

    /**
     * 视频地址
     */
    @TableField("video_url")
    private String videoUrl;

    /**
     * 盘点状态 1、待盘点  2待重新盘点 3、丢失 4正常
     */
    @TableField("inventory_status")
    private Integer inventoryStatus;

    /**
     * 审核状态 1、待审核  2通过 3、不通过
     */
    @TableField("audit_status")
    private Integer auditStatus;

    /**
     * 丢失原因
     */
    @TableField("loss_reason")
    private String lossReason;

    /**
     * 拒绝原因
     */
    @TableField("reject_reason")
    private String rejectReason;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField("update_time")
    private Date updateTime;

    /**
     * 盘点时间
     */
    @TableField("inventory_time")
    private Date inventoryTime;

    /**
     * 盘点人员
     */
    @TableField("inventory_user")
    private Long inventoryUser;

    /**
     * 审核人
     */
    @TableField("audit_user")
    private Long auditUser;

    /**
     * 审核时间
     */
    @TableField("audit_time")
    private Date auditTime;

    /**
     * 删除状态 1、删除  2正常
     */
    @TableField("deleted")
    private Integer deleted;

    /**
     * 统计次数
     */
    @TableField("collect_num")
    private Integer collectNum;
}
