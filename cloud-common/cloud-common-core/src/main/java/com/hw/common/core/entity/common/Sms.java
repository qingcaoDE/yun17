package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_sms")
public class Sms implements Serializable {

    private static final long serialVersionUID = 2626065647986060947L;

    public static final int MSG_TYPE_DEF = 0;

    public static final int MSG_TYPE_VALIDATE = 1;

    public static final int MSG_TYPE_PAY_PWD = 2;

    public static final int MSG_TYPE_OTHER = 3;

    @TableId(value = "sms_pk", type = IdType.AUTO)
    private Long smsPk;

    @TableField(value = "phone")
    private String phone;

    @TableField(value = "content")
    private String content;

    @TableField(value = "msg_type")
    private int msgType;

    @TableField(value = "status")
    private String status;

    @TableField(value = "send_id")
    private String sendId;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     *  账号类型 1、商户 2、骑手
     */
    @TableField(value = "user_type")
    private Integer userType;

    private transient String userTypeName;

    /**
     * 登录名 系统用户是loginName 普通用户时手机号码
     */
    @TableField(value = "login_name")
    private String loginName;

}
