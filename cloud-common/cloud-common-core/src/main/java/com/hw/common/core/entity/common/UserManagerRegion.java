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
 * 用户管理区域(UserManagerRegion)表实体类
 *
 * @author caineng
 * @since 2022-06-21 10:45:40
 */
@Data
@TableName("t_user_manager_region")
public class UserManagerRegion implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //区域  完整省  市  区    
    @TableField(value = "region")
    private String region;

    //区域编码  备用    
    @TableField(value = "region_code")
    private Integer regionCode;

    //用户id    
    @TableField(value = "sys_user_id")
    private Long sysUserId;

    //状态    
    @TableField(value = "status")
    private Integer status;

    //创建时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


    @TableField(value = "operate_user")
    private Long operateUser;


    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;


}

