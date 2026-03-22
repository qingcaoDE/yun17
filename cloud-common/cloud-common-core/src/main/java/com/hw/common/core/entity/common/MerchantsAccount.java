package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 商户（车行）(MerchantsAccount)表实体类
 *
 * @author caineng
 * @since 2022-06-08 09:17:54
 */
@Data
@TableName("t_merchants_account")
public class MerchantsAccount implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    public static final int ACCOUNT_TYPE_ALI_CONTRACT = 0;
    public static final int ACCOUNT_TYPE_ALI = 1;
    public static final int ACCOUNT_TYPE_WX = 2;

    //主键id    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行名称    
    @TableField(value = "merchants_id")
    private Long merchantsId;


    @TableField(value = "merchants_name")
    private String merchantsName;

    //可提现    
    @TableField(value = "able_withdrawal")
    private BigDecimal ableWithdrawal;

    //已提现    
    @TableField(value = "already_withdrawal")
    private BigDecimal alreadyWithdrawal;

    //冻结金额    
    @TableField(value = "frozen_balance")
    private BigDecimal frozenBalance;

    //收入流水总额    
    @TableField(value = "flow_in")
    private BigDecimal flowIn;

    //支出流水总额    
    @TableField(value = "flow_out")
    private BigDecimal flowOut;

    /**
     * 余额
     */
    @TableField(value = "balance")
    private BigDecimal balance;

    @TableField(value = "status")
    private Integer status;

    /**
     * 1 支付宝 2 微信
     */
    @TableField(value = "account_type")
    private Integer accountType;

    //创建时间    
    @TableField(value = "create_time")
    private Date createTime;

    //操作人    
    @TableField(value = "operator_user")
    private Long operatorUser;

    //修改时间    
    @TableField(value = "update_time")
    private Date updateTime;
    
    public void setDefault(){
        this.setBalance(new BigDecimal("0.00"));
        this.setFrozenBalance(new BigDecimal("0.00"));
        this.setAbleWithdrawal(new BigDecimal("0.00"));
        this.setAlreadyWithdrawal(new BigDecimal("0.00"));
        this.setFlowIn(new BigDecimal("0.00"));
        this.setFlowOut(new BigDecimal("0.00"));
        this.setAccountType(MerchantsAccount.ACCOUNT_TYPE_WX);
        this.setStatus(MerchantsAccount.STATUS_OK);
        this.setCreateTime(new Date());
        this.setUpdateTime(new Date());
    }


}

