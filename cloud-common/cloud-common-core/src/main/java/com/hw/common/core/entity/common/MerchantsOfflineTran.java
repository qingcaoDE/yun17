package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 商户线下凭证交易(MerchantsOfflineTran)
 *
 * @author caineng
 * @since 2022-07-27 17:24:55
 */
@Data
@TableName("t_merchants_offline_tran")
public class MerchantsOfflineTran implements Serializable {

    private static final long serialVersionUID = -15L;

    public static final int REVIEW_STATUS_DEF = 0;

    public static final int REVIEW_STATUS_SUCCESS = 1;

    public static final int REVIEW_STATUS_FAIL = 2;

    /**
     * 收入
     */
    public static final int TRAN_TYPE_IN = 1;

    /**
     * 支出
     */
    public static final int TRAN_TYPE_OUT = 2;


    @TableId(value = "offline_tran_pk", type = IdType.AUTO)
    private Long offlineTranPk;

    //1 银行    
    @TableField(value = "tran_item")
    private Integer tranItem;

    //1 收入2 支出    
    @TableField(value = "tran_type")
    private Integer tranType;

    //交易金额    
    @TableField(value = "tran_amount")
    private Long tranAmount;


    @TableField(value = "user_name")
    private String userName;


    @TableField(value = "file_pk")
    private Long filePk;

    @TableField(value = "merchants_id")
    private Long merchantsId;


    @TableField(value = "operator_pk")
    private Long operatorPk;


    @TableField(value = "review_operator_pk")
    private Long reviewOperatorPk;

    //0 未审核 1 审核通过 2 审核不通过    
    @TableField(value = "review_status")
    private Integer reviewStatus;


    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;


    @TableField(value = "review_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date reviewTime;

    @TableField(exist = false)
    private String operatorName;

    @TableField(exist = false)
    private String merchantsName;

    @TableField(exist = false)
    private String reviewOperatorName;

    @TableField(exist = false)
    private String fileUrl;

    @TableField(exist = false)
    private String tranAmountStr;

    /**
     * 文件相对路径
     */
    @JsonIgnore
    private transient String ossPatch;


}

