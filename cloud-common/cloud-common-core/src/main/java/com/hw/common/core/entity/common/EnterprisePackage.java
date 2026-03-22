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
 * 企业客户套餐(EnterprisePackage)表实体类
 *
 * @author caineng
 * @since 2022-05-08 16:40:10
 */
@Data
@TableName("t_enterprise_package")
public class EnterprisePackage implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    //主键id    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行id（t_merchants）    
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //企业客户（配送站）t_enterprise id    
    @TableField(value = "enterprise_id")
    private Long enterpriseId;

    //创建时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //套餐名称    
    @TableField(value = "name")
    private String name;

    //购买天数    
    @TableField(value = "buy_days")
    private Integer buyDays;

    //购买金额，分    
    @TableField(value = "buy_money")
    private Integer buyMoney;

    //开始时间    
    @TableField(value = "start_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date startTime;

    //截至时间    
    @TableField(value = "end_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    //状态  0：无效，1：正常，2：删除    
    @TableField(value = "status")
    private Integer status;

    //操作人    
    @TableField(value = "operator_user")
    private Long operatorUser;

    //修改时间    
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    private Integer useDay;

    //剩余天数
    @TableField(exist = false)
    private int remainDays;
    //启用时间
    @TableField(exist = false)
    private String startDate;

}

