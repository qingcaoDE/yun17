package com.hw.system.vo.statistics;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description (流水明细VO)
 * @PackageName com.hw.supere.vo.statistics
 * @Classname FlowDetailsVO
 * @Author hewen
 * @Date 2023/4/5 22:16
 */
@Data
@ExcelIgnoreUnannotated
public class FlowDetailsVO implements Serializable {

    private static final long serialVersionUID = -1255839289025082647L;

    /**
     * 商户id
     */
    private Long merchantsId;

    /**
     * 统计对象名称
     */
    @ExcelProperty(value = "统计对象名称")
    private String merchantsName;

    /**
     * 商户类型 0、平台  1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
     */
    private Integer merchantsType;

    @ExcelProperty(value = "商户类型")
    private String merchantsTypeName;

    /**
     * 项目名称
     */
    @ExcelProperty(value = "项目名称")
    private String transactionName;

//银行提报金额

    /**
     * 交易类型 1 充值 2 提现  3 转账 4 押金 5 租车租金 6 商户保障服务费 7 损耗费用 8 服务费 9 银行 10 买车
     *  11 推荐奖励 12 分润 13 分期购车 14 逾期费用 15 技术费 16 取车佣金 17 还车佣金 18 还车尾款 19 违章 20 寻车费
     *  101 技术服务费 102 平台保障服务费 103 代扣手续费 104 支付6‰手续费 111 全款购
     */
    private Integer transactionItem;

    /**
     * 收款方/付款方
     */
    @ExcelProperty(value = "收款方/付款方")
    private String userName;

    /**
     * 收支类型 1 收入 2 支出
     */
    private Integer transactionActionType;

    @ExcelProperty(value = "收支类型")
    private String transactionActionTypeName;

    /**
     * 交易金额
     */
    @ExcelProperty(value = "交易金额(元)")
    private BigDecimal transactionAmount;

    /**
     * 余额
     */
    @ExcelProperty(value = "余额(元)")
    private BigDecimal balance;

    /**
     * 交易类型 1 支付宝 2 微信
     */
    private Integer payType;

    /**
     * 交易时间
     */
    @ColumnWidth(17)
    @ExcelProperty(value = "交易时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 渠道id
     */
    private Long channelPk;

    /**
     * 骑手 用户名称
     */
    private String tUserName;

    /**
     * 渠道 用户名称
     */
    private String tChannelName;

    /**
     * 系统 用户名称
     */
    private String systemUserName;

}
