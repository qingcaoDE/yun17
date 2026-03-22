package com.hw.common.core.constants.workorder;

/**
 * description:工单发送记录表枚举
 * author:dyx
 * date:2023/4/11 14:12
 **/
public class WorkOrderSendRecordConstants {

    /**
     * 删除状态，1删除
     */
    public static final Integer WORK_ORDER_SEND_DELETE_YES = 1;

    /**
     * 删除状态，2未删除
     */
    public static final Integer WORK_ORDER_SEND_DELETE_NO = 2;

    /**
     * 发送状态，1未发送
     */
    public static final Integer WORK_ORDER_SEND_STATUS_DEF = 1;

    /**
     * 发送状态, 2发送
     */
    public static final Integer WORK_ORDER_SEND_STATUS_YES = 2;

    /**
     * 工单状态，1未开始
     */
    public static final Integer WORK_ORDER_STATUS_DEF = 1;

    /**
     * 工单状态， 2进行中
     */
    public static final Integer WORK_ORDER_STATUS_ON = 2;

    /**
     * 工单状态, 3已撤销
     */
    public static final Integer WORK_ORDER_STATUS_CANCEL = 3;

    /**
     * 工单状态 4按时完成
     */
    public static final Integer WORK_ORDER_STATUS_SUCCESS_IN_TIME = 4;

    /**
     * 工单状态，5超时进行中
     */
    public static final Integer WORK_ORDER_STATUS_ON_OVERTIME = 5;

    /**
     * 工单状态，6.未完成已结束
     */
    public static final Integer WORK_ORDER_STATUS_END_FAIL = 6;

    /**
     * 工单状态，7超时完成
     */
    public static final Integer WORK_ORDER_STATUS_SUCCESS_OVERTIME = 7;

}
