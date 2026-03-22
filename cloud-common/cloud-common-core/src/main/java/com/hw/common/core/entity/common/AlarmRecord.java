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
 * 告警记录(AlarmRecord)表实体类
 *
 * @author caineng
 * @since 2022-07-05 11:24:47
 */
@Data
@TableName("t_alarm_record")
public class AlarmRecord implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    //0待处理  1已处理
    public static final int STATUS_UN_HANDLE = 0;
    public static final int STATUS_HANDLE = 1;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //商户id    
    @TableField(value = "merchants_id")
    private Long merchantsId;

    //用户id    
    @TableField(value = "user_id")
    private Long userId;

    //用户标签id    
    @TableField(value = "label_id")
    private Long labelId;

    //车辆id    
    @TableField(value = "device_id")
    private Long deviceId;

    //类型 1 租用中没有产生未移告警    
    @TableField(value = "type")
    private Integer type;

    // 0 未处理  1已处理    
    @TableField(value = "status")
    private Integer status;

    //告警原因    
    @TableField(value = "alarm_reason")
    private String alarmReason;

    //创建时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //创建人    
    @TableField(value = "create_operate")
    private Long createOperate;

    //处理人    
    @TableField(value = "handle_user")
    private Long handleUser;

    //处理时间    
    @TableField(value = "handle_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date handleTime;

    //处理备注    
    @TableField(value = "handles_remark")
    private String handlesRemark;


}

