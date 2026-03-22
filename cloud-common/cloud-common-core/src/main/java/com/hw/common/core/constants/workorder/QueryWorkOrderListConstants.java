package com.hw.common.core.constants.workorder;

/**
 * description: 查询工单枚举值
 * author:dyx
 * date:2023/4/11 14:04
 **/
public class QueryWorkOrderListConstants {
    /**
     * 工单状态，1进行中
     */
    public static final Integer QUERY_STATUS_ON = 1;

    /**
     * 工单状态，2已完结
     */
    public static final Integer QUERY_STATUS_END = 2;

    /**
     * 工单状态，3已撤销
     */
    public static final Integer QUERY_STATUS_CANCEL = 3;

    /**
     * 查询类型，1全部
     */
    public static final int QUERY_TYPE_ALL = 1;

    /**
     * 查询类型，2今日
     */
    public static final int QUERY_TYPE_TODAY = 2;

    /**
     * 查询类型，3 7天内
     */
    public static final int QUERY_TYPE_WEEK = 3;

    /**
     * 查询类型，4 30天内
     */
    public static final int QUERY_TYPE_MONTH = 4;
}
