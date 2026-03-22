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
 * 通知用户表(UserNotice)表实体类
 *
 * @author caineng
 * @since 2022-06-30 21:54:21
 */
@Data
@TableName("t_user_notice")
public class UserNotice implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_DRAFT = 0;
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //商户id    
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //标题    
    @TableField(value = "title")
    private String title;

    //内容    
    @TableField(value = "content")
    private String content;

    //0草稿  1已发布 2删除    
    @TableField(value = "status")
    private Integer status;


    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;


    @TableField(value = "create_user")
    private Long createUser;


    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;


    @TableField(value = "update_user")
    private Long updateUser;


}

