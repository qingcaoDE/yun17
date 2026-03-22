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
 * @Description 免押条件
 * @author Administrator
 * @version 1.0.0
 */
@Data
@TableName("t_free_deposit")
public class FreeDeposit implements Serializable {

    private static final long serialVersionUID = -19L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;

    public static final int STATUS_DEL = 2;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 车行id（t_merchants）
     */
    @TableField(value = "merchants_id")
    private Long merchantsId;

    /**
     * 支付宝芝麻分
     */
    @TableField("score")
    private Integer score;

    /**
     * 状态  0:不可用，1：可用，2：删除
     */
    @TableField("status")
    private Integer status;

    /**
     * 备注
     */
    @TableField(value = "remark")
    private String remark;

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
