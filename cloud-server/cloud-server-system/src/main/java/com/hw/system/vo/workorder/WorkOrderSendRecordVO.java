package com.hw.system.vo.workorder;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @Description (工单发送记录vo)
 * @PackageName com.hw.supere.vo.workorder
 * @Classname WorkOrderSendRecordVO
 * @Author hewen
 * @Date 2023/4/11 17:17
 */
@Data
@ExcelIgnoreUnannotated
public class WorkOrderSendRecordVO implements Serializable {

    private static final long serialVersionUID = 5511349806978210838L;

    private Long id;

    /**
     * 发送工单id
     */
    private Long sendRecordId;

    /**
     * 工单id
     */
    private Long workOrderId;

    /**
     * 工单名称
     */
    @ExcelProperty(value = "工单名称")
    private String workOrderName;

    /**
     * 商户名称
     */
    @ExcelProperty(value = "商户名称")
    private String merchantsName;

    /**
     * 用户名称
     */
    @ExcelProperty(value = "被指派人姓名")
    private String userName;

    /**
     * 用户id
     */
    private Long receiveUserId;

    /**
     * 计划发送时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "发送时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date planSendTime;

    /**
     * 计划完成时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "截止时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date planCompleteTime;

    /**
     * 工单详情
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "工单内容")
    private String detail;

    /**
     * 发送状态，1未发送， 2发送
     */
    private Integer sendStatus;

    @ExcelProperty(value = "发送状态")
    private String sendStatusName;

    /**
     * 工单状态，1未开始 2进行中 3已撤销 4按时完成 5超时进行中 6 未完成已结束 7超时完成
     */
    private Integer workOrderStatus;

    @ExcelProperty(value = "工单状态")
    private String workOrderStatusName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 审核状态
     */
    private Integer auditStatus;

    /**
     * 工单类型 1、项目类 2、运营类 3、管理类
     */
    private Integer workOrderType;

    /**
     * 重复类型 1、不重复 2、按天重复 3、按周重复 4、按月重复
     */
    private Integer repeatType;

    /**
     * 截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date endTime;

    /**
     * 发起者
     */
    private String initiatorName;

    /**
     * 是否超时 1、是 2、否
     */
    private Integer overtime;

    /**
     * 商户id
     */
    private Long merchantsId;

    /**
     * 反馈记录
     */
    private List<WorkHandleRecordVo> workHandleRecordVOS;

    @Data
    public static class WorkHandleRecordVo {
        /**
         * 处理状态，1.待审核 2.驳回 3.已通过 4.未达成目标结束 5延期
         */
        private Integer handleStatus;

        /**
         * 反馈详情
         */
        private String submitDetail;

        /**
         * 反馈时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date submitTime;

        /**
         * 审核时间
         */
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
        private Date auditTime;

        /**
         * 审核文本
         */
        @TableField("audit_detail")
        private String auditDetail;

    }

}
