package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 用户投诉
 */
@Data
@TableName("t_user_proposal")
public class UserProposal {

    public static final Integer STATUS_DEF = 0;

    public static final Integer STATUS_OK = 1;


    public static final int COMPLAINT_ROLE_SYSTEM = 2;

    public static final int COMPLAINT_ROLE_MERCHANTS = 1;


    public static final int COMPLAINT_ITEM_DEVICE = 1;

    public static final int COMPLAINT_ITEM_MONEY = 2;

    public static final int COMPLAINT_ITEM_MANNER = 3;

    public static final int COMPLAINT_ITEM_OTHER = 4;


    @TableId(value = "proposal_pk", type = IdType.AUTO)
    private Long proposalPk;

    @TableField(value = "user_pk")
    private Long userPk;

    @TableField(value = "type")
    private Integer type;

    @TableField(value = "msg")
    private String msg;

    @TableField(value = "imgs")
    private String imgs;

    @TableField(value = "status")
    private Integer status;

    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    @TableField(value = "handle_user_id")
    private Long handleUserId;

    @TableField(exist = false)
    private String userName;

    //联系电话
    private transient String userPhone;

    @TableField(exist = false)
    private List<String> imagList;


    //     1 商户 2 平台
    @TableField(value = "complaint_role")
    private Integer complaintRole;


    @TableField(value = "merchants_pk")
    private Long merchantsPk;

    @TableField(value = "order_id")
    private Long orderId;

    @TableField(exist = false)
    private String merchantsName;


    @TableField(value = "complaint_item")
    private Integer complaintItem;

    @TableField(value = "feed_back")
    private String feedBack;

}
