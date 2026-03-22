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
 * 车行-企业客户合同(MerchantsEnterprise)表实体类
 *
 * @author caineng
 * @since 2022-05-08 16:41:11
 */
@Data
@TableName("t_merchants_enterprise")
public class MerchantsEnterprise implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    //主键id    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行id（t_merchants）    
    @TableField(value = "merchants_id")
//    @JsonIgnore   保存的时候需要存储，不可以忽略
    private Long merchantsId;

    //企业客户（配送站）t_enterprise id    
    @TableField(value = "enterprise_id")
//    @JsonIgnore   保存的时候需要存储，不可以忽略
    private Long enterpriseId;

    //合同地址    
    @TableField(value = "contract_url")
    private String contractUrl;

    //创建时间    
    @TableField(value = "create_time")
    @JsonIgnore
    private Date createTime;

    //业务员    
    @TableField(value = "salesman")
    private String salesman;

    //业务员联系电话    
    @TableField(value = "salesman_phone")
    private String salesmanPhone;

    //合作开始时间    
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    //合作截至时间    
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    //状态  0：无效，1：正常，2：删除    
    @TableField(value = "status")
    private Integer status;

    //操作人    
    @TableField(value = "operator_user")
    @JsonIgnore
    private Long operatorUser;

    //修改时间    
    @TableField(value = "update_time")
    @JsonIgnore
    private Date updateTime;


}

