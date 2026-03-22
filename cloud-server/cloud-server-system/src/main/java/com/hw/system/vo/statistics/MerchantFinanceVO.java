package com.hw.system.vo.statistics;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description (商户财务vo)
 * @PackageName com.hw.supere.vo.statistics
 * @Classname MerchantFinanceVO
 * @Author hewen
 * @Date 2023/3/31 21:28
 */
@Data
@ExcelIgnoreUnannotated
public class MerchantFinanceVO implements Serializable {

    private static final long serialVersionUID = -5692252550972310540L;

    /**
     * 商户id
     */
    private Long merchantsId;

    /**
     * 账号类型 1、直营账号  2、代理商 3、普通商户 10 车辆厂家 11、中控厂家
     */
    private Integer merchantsType;

    /**
     * 账号类型名称
     */
    @ExcelProperty(value = "商户类型", index = 1)
    private String merchantsTypeName;

    /**
     * 商户名称
     */
    @ExcelProperty(value = "商户名称", index = 0)
    private String merchantsName;

    /**
     * 商户账号id
     */
    private Long merchantsAccountId;

    /**
     * 租金收入
     */
    @ExcelProperty(value = "租金收入(元)")
    private BigDecimal rentIncome;

    /**
     * 全款购收入
     */
    @ExcelProperty(value = "全款购收入(元)")
    private BigDecimal fullPaymentIncome;

    /**
     * 分期总收入
     */
    @ExcelProperty(value = "以租代购收入(元)")
    private BigDecimal fqFeeIncome;

    /**
     * 商户充值收入
     */
    @ExcelProperty(value = "充值收入(元)")
    private BigDecimal rechargeIncome;

    /**
     * 商户服务收入
     */
    @ExcelProperty(value = "商户服务收入(元)")
    private BigDecimal merchantServicesIncome;

    /**
     * 逾期费用收入
     */
    @ExcelProperty(value = "逾期收入(元)")
    private BigDecimal delayFeeIncome;

    /**
     * 损耗收入
     */
    @ExcelProperty(value = "损耗收入(元)")
    private BigDecimal lossIncome;

    /**
     * 押金收入
     */
    @ExcelProperty(value = "押金收入(元)")
    private BigDecimal depositIncome;

    /**
     * 违章费用收入
     */
    @ExcelProperty(value = "违章处罚金额(元)")
    private BigDecimal returnTrafficIncome;

    /**
     * 违章服务费用收入
     */
    @ExcelProperty(value = "处理违章服务费(元)")
    private BigDecimal returnTrafficServiceIncome;

    /**
     * 还车尾款收入
     */
    @ExcelProperty(value = "还车尾款收入(元)")
    private BigDecimal returnEndIncome;

    /**
     * 还电池尾款收入
     */
    @ExcelProperty(value = "还电池尾款收入(元)")
    private BigDecimal returnBatteryEndIncome;

    /**
     * 租电池租金收入
     */
    @ExcelProperty(value = "租电池租金收入(元)")
    private BigDecimal rentBatteryIncome;

    /**
     * 寻车费收入
     */
    @ExcelProperty(value = "寻车费收入(元)")
    private BigDecimal findMoneyIncome;

    /**
     * 寻电池费收入
     */
    @ExcelProperty(value = "寻电池费收入(元)")
    private BigDecimal findBatteryMoneyIncome;

    /**
     * 银行账户收入
     */
    @ExcelProperty(value = "银行账户收入(元)")
    private BigDecimal bakFeeIncome;

    /**
     * 电话卡分销佣金收入
     */
    @ExcelProperty(value = "电话卡分销佣金收入(元)")
    private BigDecimal phoneCardDistributionIncome;

    /**
     * 配件收入
     */
    @ExcelProperty(value = "配件收入(元)")
    private BigDecimal partsIncome;

    /**
     * 骑手装备收入
     */
    @ExcelProperty(value = "骑手装备收入(元)")
    private BigDecimal partsEquipmentIncome;

    /**
     * 用户自定义缴费收入
     */
    @ExcelProperty(value = {"用户自定义缴费收入(元)"})
    private BigDecimal userDefinedIncome;

    /**
     * 退租金支出
     */
    @ExcelProperty(value = "退租金支出(元)")
    private BigDecimal longRentExpenditure;

    /**
     * 退押金支出
     */
    @ExcelProperty(value = "退押金支出(元)")
    private BigDecimal depositExpenditure;

    /**
     * 推荐有奖支出
     */
    @ExcelProperty(value = "推荐有奖支出(元)")
    private BigDecimal recommendExpenditure;

    /**
     * 用车分润支出
     */
    @ExcelProperty(value = "用车分润支出(元)")
    private BigDecimal shareExpenditure;

    /**
     * 电池分润支出
     */
    @ExcelProperty(value = "电池分润支出(元)")
    private BigDecimal batteryShareExpenditure;

    /**
     * 技术服务费支出
     */
    @ExcelProperty(value = "技术服务费支出(元)")
    private BigDecimal serviceChargeExpenditure;

    /**
     * 提现支出
     */
    @ExcelProperty(value = "提现支出(元)")
    private BigDecimal withdrawalExpenditure;

    /**
     * 取车佣金支出
     */
    @ExcelProperty(value = "取车佣金支出(元)")
    private BigDecimal channelGetExpenditure;

    /**
     * 还车佣金支出
     */
    @ExcelProperty(value = "还车佣金支出(元)")
    private BigDecimal channelReturnExpenditure;

    /**
     * 电池提报支出
     */
    @ExcelProperty(value = "电池提报支出(元)")
    private BigDecimal batteryOutExpenditure;

    /**
     * 电池佣金支出
     */
    @ExcelProperty(value = "电池佣金支出(元)")
    private BigDecimal batteryCommissionExpenditure;

    /**
     * 电话卡推广佣金支出
     */
    @ExcelProperty(value = "电话卡推广佣金支出(元)")
    private BigDecimal phoneCardGeneralizationOut;

    /**
     * 配件支出
     */
    @ExcelProperty(value = "配件支出(元)")
    private BigDecimal partsExpenditure;

    /**
     * 骑手装备支出
     */
    @ExcelProperty(value = "骑手装备支出(元)")
    private BigDecimal partsEquipmentExpenditure;

    /**
     * 结算金额
     */
    @ExcelProperty(value = "结算金额(元)")
    private BigDecimal settlementMoney;

    /**
     * 余额
     */
    @ExcelProperty(value = "余额(元)")
    private BigDecimal balance;

}
