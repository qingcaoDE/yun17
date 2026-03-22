package com.hw.common.core.constants.workorder;

/**
 * description:
 * author:dyx
 * date:2023/4/11 14:06
 **/
public class WorkOrderHandleRecordConstants {
    /**
     * 处理状态, 1待审核
     */
    public static final Integer HANDLE_STATUS_AUDIT_WAITING = 1;

    /**
     * 处理状态 2.驳回
     */
    public static final Integer HANDLE_STATUS_REJECT = 2;

    /**
     * 处理状态，3.已通过
     */
    public static final Integer HANDLE_STATUS_PASS = 3;

    /**
     *  4.未达成目标结束
     */
    public static final Integer HANDLE_STATUS_END_FAIL = 4;

    /**
     *  5.延期
     */
    public static final Integer HANDLE_STATUS_DELAY = 5;
}
