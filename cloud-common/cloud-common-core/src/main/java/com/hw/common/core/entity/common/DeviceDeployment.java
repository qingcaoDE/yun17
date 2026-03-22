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
 * 车辆调配记录(DeviceDeployment)表实体类
 *
 * @author caineng
 * @since 2022-07-05 11:24:49
 */
@Data
@TableName("t_device_deployment")
public class DeviceDeployment implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:待审核，1：已审核，2：审核不通过
    public static final int STATUS_UN_AUDIT = 0;
    public static final int STATUS_PASS = 1;
    public static final int STATUS_NO_PASS = 2;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //老车辆id    
    @TableField(value = "device_id")
    private Long deviceId;

    //老车辆商户id    
    @TableField(value = "old_merchants_id")
    private Long oldMerchantsId;

    //新车辆商户Id    
    @TableField(value = "new_merchants_id")
    private Long newMerchantsId;

    //0待审核  1已审核  2审核不通过 审核通过方可调配    
    @TableField(value = "status")
    private Integer status;

    //申请时间    
    @TableField(value = "apply_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date applyTime;

    //审核时间    
    @TableField(value = "audit_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date auditTime;

    //审核人    
    @TableField(value = "audit_user")
    private Long auditUser;

    //创建时间    
    @TableField(value = "create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    //更新时间    
    @TableField(value = "update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date updateTime;

    //操作人    
    @TableField(value = "operate_user")
    private Long operateUser;

}

