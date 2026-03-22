package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * (BakPaymentRecord)表实体类
 *
 * @author caineng
 * @since 2022-07-27 21:11:50
 */
@Data
@TableName("t_bak_payment_record")
public class BakPaymentRecord implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    public static final int AUDIT_INIT = 0;//待审核
    public static final int AUDIT_PASS = 1;//审核通过
    public static final int AUDIT_NO_PASS = 2;//审核拒绝


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;


    @TableField(value = "merchants_pk")
    private Integer merchantsPk;

    @TableField(value = "item_type")
    private Integer itemType;


    @TableField(value = "type")
    private Integer type;


    @TableField(value = "pay_user")
    private String payUser;


    @TableField(value = "pay_money")
    private Long payMoney;


    @TableField(value = "file_url")
    private String fileUrl;


    @TableField(value = "status")
    private Integer status;


    @TableField(value = "audit_status")
    private Integer auditStatus;


    @TableField(value = "audit_user")
    private Long auditUser;


    @TableField(value = "audit_time")
    private Date auditTime;


    @TableField(value = "create_time")
    private Date createTime;


    @TableField(value = "create_user")
    private Long createUser;


    @TableField(value = "update_time")
    private Date updateTime;


    @TableField(value = "update_user")
    private Long updateUser;


}

