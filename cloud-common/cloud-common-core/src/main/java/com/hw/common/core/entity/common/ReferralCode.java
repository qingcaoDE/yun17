package com.hw.common.core.entity.common;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;


/**
 * 推荐码(ReferralCode)
 */
@Data
@TableName("t_referral_code")
public class ReferralCode implements Serializable {


    public static final int TYPE_REPAIR_SHOP = 1;
    public static final int TYPE_CHANNEL = 2;
    public static final int TYPE_CHANNEL_USER = 3;

    public static final int TYPE_USER = 4;

    @TableId(value = "referral_code_pk", type = IdType.AUTO)
    private Long referralCodePk;

    @TableField(value = "referral_code")
    private String referralCode;

    //1维修店 2 渠道商 3渠道用户
    @TableField(value = "type")
    private Integer type;

    //主题ID
    @TableField(value = "subject_id")
    private Long subjectId;

    /**
     * 渠道下 用户
     */
    @TableField(value = "user_id")
    private String userId;

    @TableField(value = "create_time")
    private Date createTime;

}

