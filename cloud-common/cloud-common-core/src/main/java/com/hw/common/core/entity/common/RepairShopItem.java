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
 * 修理店服务项目(RepairShopItem)表实体类
 *
 * @author caineng
 * @since 2022-07-27 11:38:23
 */
@Data
@TableName("t_repair_shop_item")
public class RepairShopItem implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0待审核  1审核通过 2 删除  3审核拒绝
    public static final int STATUS_INIT = 0;
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;
    public static final int STATUS_UN_OK = 3;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;


    @TableField(value = "repair_shop_id")
    private Long repairShopId;


    @TableField(value = "content")
    private String content;


    @TableField(value = "status")
    private Integer status;


    @TableField(value = "audit_user")
    private Long auditUser;


    @TableField(value = "audit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;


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


    @TableField(value = "img_file_list")
    private String imgFileList;

}

