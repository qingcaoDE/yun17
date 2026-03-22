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
 * (TChangeDevice)表实体类
 *
 * @author makejava
 * @since 2022-06-01 23:23:51
 */
@Data
@TableName("t_change_device")
public class ChangeDevice implements Serializable {

    private static final long serialVersionUID = 697249750746935496L;

    //状态，0：待处理，1：同意，2：拒绝 3取消
    public static final Integer STATUS_DEF = 0;
    public static final Integer STATUS_PASS = 1;
    public static final Integer STATUS_REJECT = 2;
    public static final Integer STATUS_CANCEL = 3;

    // 1有损耗，2无损耗
    public static final int HAS_LOSS_YES = 1;
    public static final int HAS_LOSS_NO = 2;

    @TableId(value = "change_pk", type = IdType.AUTO)
    private Long changePk;

    /**
     * 用户id
     */
    @TableField(value = "user_pk")
    private Long userPk;

    /**
     * 旧车辆id
     */
    @TableField(value = "device_pk")
    private Long devicePk;

    /**
     * 原因
     */
    @TableField(value = "reason")
    private String reason;

    /**
     * 旧商户id
     */
    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    /**
     * 状态，0：待处理，1：同意，2：拒绝, 3：取消
     */
    @TableField(value = "status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 审核时间
     */
    @TableField(value = "audit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    /**
     * 审核操作人id
     */
    @TableField(value = "operation_pk")
    private Long operationPk;

    /**
     * 订单id
     */
    @TableField(value = "order_pk")
    private Long orderPk;

    /**
     * 新车辆id
     */
    @TableField(value = "new_device_pk")
    private Long newDevicePk;

    /**
     * 新商户id
     */
    @TableField(value = "new_merchants_pk")
    private Long newMerchantsPk;

    /**
     * 旧图片列表
     */
    @TableField(value = "old_pic_list")
    private String oldPicList;

    /**
     * 新图片列表
     */
    @TableField(value = "new_pic_list")
    private String newPicList;

    /**
     * 1有损耗，2无损耗
     */
    @TableField(value = "has_loss")
    private Integer hasLoss;

    /**
     * 新车编号
     */
    @TableField(exist = false)
    private String newDeviceSn;

    /**
     * 新车sn
     */
    @TableField(exist = false)
    private String newFrameSn;

    /**
     * 旧车编号
     */
    @TableField(exist = false)
    private String oldDeviceSn;

    /**
     * 旧车sn
     */
    @TableField(exist = false)
    private String oldFrameSn;

    /**
     * 0 未支付 1已支付
     */
    @TableField(exist = false)
    private Integer payStatus;

}

