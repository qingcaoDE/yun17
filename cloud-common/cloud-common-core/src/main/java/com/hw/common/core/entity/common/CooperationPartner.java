package com.hw.common.core.entity.common;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * @Description (合作伙伴)
 * @PackageName com.hw.core.entity.cooperation;
 * @Classname CooperationPartner
 * @Author dxy
 * @Date 2023-05-16 04:07 
 */
@Data
@TableName("t_cooperation_partner")
@ExcelIgnoreUnannotated
public class CooperationPartner implements Serializable {

    private static final long serialVersionUID = 7873557171578044762L;

    /**
     * 合作状态 1绑定，2解绑，3删除
     */
    public static final Integer COOPERATION_STATUS_BINDING = 1;

    public static final Integer COOPERATION_STATUS_UNBINDING = 2;

    public static final Integer COOPERATION_STATUS_DELETED = 3;

    /**
     * 合作类型 2合作伙伴，4推广用户
     */
    public static final Integer COOPERATION_TYPE_CHANNEL = ReferralCode.TYPE_CHANNEL;

    public static final Integer COOPERATION_TYPE_USER = ReferralCode.TYPE_USER;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 商户id
     */
    @TableField("merchants_pk")
    private Long merchantsPk;

    /**
     * 合作码
     */
    @TableField("referral_code")
    @ExcelProperty(value = "合作码", index = 2)
    private String referralCode;

    /**
     * 分组id
     */
    @TableField("group_id")
    private Long groupId;

    /**
     * 推广用户id
     */
    @TableField("user_pk")
    private Long userPk;

    /**
     * 合作伙伴id
     */
    @TableField("channel_pk")
    private Long channelPk;

    /**
     * 合作类型 2合作伙伴，4推广用户
     */
    @TableField("cooperation_type")
    private Integer cooperationType;

    /**
     * 合作状态 1绑定，2解绑，3删除
     */
    @TableField("cooperation_status")
    private Integer cooperationStatus;

    /**
     * 业务员
     */
    @TableField("salesman")
    private Long salesman;

    /**
     * 操作人
     */
    @TableField("operator_user")
    private Long operatorUser;

    /**
     * 创建时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "创建时间",index = 6)
    @DateTimeFormat("yyyy-MM-dd")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date createTime;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    /**
     * 绑定时间
     */
    @TableField("binding_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date bindingTime;

    /**
     * 解绑时间
     */
    @TableField("unbinding_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date unbindingTime;

}
