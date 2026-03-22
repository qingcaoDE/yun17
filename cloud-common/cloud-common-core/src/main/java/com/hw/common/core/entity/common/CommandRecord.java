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
 * 指令下发记录表(CommandRecord)表实体类
 *
 * @author caineng
 * @since 2022-06-15 14:26:56
 */
@Data
@TableName("t_command_record")
public class CommandRecord implements Serializable {

    private static final long serialVersionUID = -15L;

    // 0:不可用，1：可用，2：删除
    public static final int STATUS_OK = 1;
    public static final int STATUS_DEL = 2;

    public static final int COMMAND_TYPE_OPEN = 1;
    public static final int COMMAND_TYPE_CLOSE = 2;
    public static final int COMMAND_TYPE_RESTART = 19;
    public static final int COMMAND_TYPE_FIND = 15;
    public static final int COMMAND_START_MILEAGE = 20;//开始里程
    public static final int COMMAND_CLEAR_MILEAGE = 21;//清除里程


    public static final int COMMAND_CUSTOM = 30;//自定义协议
    /**
     * 未执行
     */
    public static final int HAS_EXECUTE_NO = 0;

    /**
     * 已执行
     */
    public static final int HAS_EXECUTE_YES = 1;

    /**
     * 执行结果，0默认
     */
    public static final int EXECUTE_RESULT_DEF = 0;

    /**
     * 执行结果， 1执行成功
     */
    public static final int EXECUTE_RESULT_SUCCESS = 1;

    /**
     * 执行结果，2执行失败
     */
    public static final int EXECUTE_RESULT_FAILED = 2;

    /**
     * 执行结果, 3超时(可以依据执行了，结果为默认值则超时)
     */
    public static final int EXECUTE_RESULT_TIMEOUT = 3;

    /**
     * 执行结果，4断线(只为了标记,根据未执行可以判断出直接断线）
     */
    public static final int EXECUTE_RESULT_OUTLINE = 4;


    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    //用户id
    @TableField(value = "user_id")
    private Long userId;

    //用户名称
    @TableField(value = "user_name")
    private String userName;

    //关联消息id
    @TableField(value = "message_id")
    private String messageId;


    @TableField(value = "device_pk")
    private Long devicePk;

    //车辆编号
    @TableField(value = "device_sn")
    private String deviceSn;


    @TableField(value = "imei")
    private String imei;


    @TableField(value = "request_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date requestTime;


    @TableField(value = "execute_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date executeTime;


    @TableField(value = "has_executed")
    private Integer hasExecuted;

    @TableField(value = "executed_result")
    private Integer executedResult;

    //1开锁2关锁3重启4升级5ip设置6定位信息获取7找车
    @TableField(value = "type")
    private Integer type;

    //ip地址
    @TableField(value = "ip_address")
    private String ipAddress;

    //域名
    @TableField(value = "realm_name")
    private String realmName;

    //端口
    @TableField(value = "port")
    private Integer port;


    @TableField(value = "time")
    private Integer time;


    @TableField(value = "mode")
    private Integer mode;

    //参数类型
    @TableField(value = "param_type")
    private Integer paramType;

    //内容
    @TableField(value = "content")
    private String content;


}

