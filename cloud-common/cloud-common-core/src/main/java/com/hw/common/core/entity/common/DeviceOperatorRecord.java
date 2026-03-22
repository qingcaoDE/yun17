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
 * 设备操作记录（冻结、报废、移交、扣押、丢失、删除）(DeviceOperatorRecord)表实体类
 *
 * @author caineng
 * @since 2022-06-25 17:37:11
 */
@Data
@TableName("t_device_operator_record")
public class DeviceOperatorRecord implements Serializable {

    private static final long serialVersionUID = -150L;


    //操作类型  1：冻结，2：报废，3:移交,4:扣押,5:丢失,6:删除
    public static final int OPERATE_TYPE_FREEZE = 1;
    public static final int OPERATE_TYPE_SCRAP = 2;
    public static final int OPERATE_TYPE_OVER = 3;
    public static final int OPERATE_TYPE_DETAIN = 4;
    public static final int OPERATE_TYPE_LOSE = 5;

    // 状态  0：未处理，1：通过（同意、接收），2：不通过（不同意、拒绝）
    public static final int STATUS_DEFAULT = 0;
    public static final int STATUS_PASS = 1;
    public static final int STATUS_REJECT = 2;

    //主键id    
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //车行id（t_merchants）    
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //设备id    
    @TableField(value = "device_pk")
    private Long devicePk;

    //操作类型  1：冻结，2：报废，3:移交,4:扣押,5:丢失,6:删除    
    @TableField(value = "operate_type")
    private Integer operateType;

    //申请时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //申请人    
    @TableField(value = "operator_user")
    private Long operatorUser;

    //移交对象id
    @TableField(value = "over_user_id")
    private Long overUserId;

    //扣押日期
    @TableField(value = "detain_date")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date detainDate;

    //文件记录id
    @TableField(value = "file_pk")
    private Long filePk;

    //备注/原因    
    @TableField(value = "remark")
    private String remark;

    //状态  0：未处理，1：通过（同意、接收），2：不通过（不同意、拒绝）    
    @TableField(value = "status")
    private Integer status;

    //审核人    
    @TableField(value = "audit_user")
    private Long auditUser;

    //修改时间    
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    //审核时间
    @TableField(value = "audit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    @TableField(exist = false)
    private String operatorName;//申请人

    @TableField(exist = false)
    private String receiveName; //移交对象

    @TableField(exist = false)
    private String auditName; //处理人

    @TableField(exist = false)
    private String deviceSn;  //设备号

    @TableField(exist = false)
    private String ossPatch;  //文件路径

    @TableField(exist = false)
    private String ossUrl;

    @TableField(exist = false)
    private String siteName;

    @TableField(exist = false)
    private String siteContact;

    @TableField(exist = false)
    private String sitePhone;


    @TableField(exist = false)
    private Integer deviceStatus;

    /**
     * 车辆持有用户id
     */
    private transient Long holderId;

}

