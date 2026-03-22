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
 * @author Administrator
 * @version 1.0.0
 * @Description 用户群体
 */
@Data
@TableName("t_user_group")
public class UserGroup implements Serializable {

    private static final long serialVersionUID = -212L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    // 默认分组，1不是，2是
    public static final int DEFAULT_NO = 1;
    public static final int DEFAULT_YES = 2;


    /**
     * 用户 ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;
    /**
     * 车行id（t_merchants）
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     * 名称
     */
    @TableField(value = "name")
    private String name;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 默认分组，1不是，2是
     */
    @TableField("default_group")
    private Integer defaultGroup;

    /**
     * 创建时间
     */
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    /**
     * 操作人
     */
    @TableField("operator_user")
    private Long operatorUser;

    /**
     * 修改时间
     */
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;


}
