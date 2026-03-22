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
 * (LoginRecord)表实体类
 *
 * @author caineng
 * @since 2022-05-31 18:52:38
 */
@Data
@TableName("sys_login_record")
public class LoginRecord implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    //主键    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //用户id    
    @TableField(value = "user_id")
    private String userId;

    //账号
    @TableField(value = "user_name")
    private String userName;

    //操作系统    
    @TableField(value = "os_name")
    private String osName;

    //设备名    
    @TableField(value = "device")
    private String device;

    //浏览器类型    
    @TableField(value = "browser_type")
    private String browserType;

    //ip地址    
    @TableField(value = "ip_address")
    private String ipAddress;

    //登录类型
    @TableField(value = "login_type")
    private Integer loginType;

    //登录时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //微信openid
    @TableField(value = "open_id")
    private String openId;

    //标识
    @TableField(value = "flag")
    private Integer flag;

    /**
     * 姓名
     */
    private transient String realName;
}

