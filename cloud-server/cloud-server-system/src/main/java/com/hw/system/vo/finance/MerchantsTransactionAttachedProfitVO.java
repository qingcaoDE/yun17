package com.hw.system.vo.finance;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Description 超管利润统计
 * @PackageName com.hw.system.vo.finance
 * @Classname MerchantsTransactionAttachedProfitVO
 * @Author hewen
 * @Date 2024/2/21 15:08
 */
@Data
@ExcelIgnoreUnannotated
public class MerchantsTransactionAttachedProfitVO implements Serializable {

	private static final long serialVersionUID = 6008800461722600236L;

	public MerchantsTransactionAttachedProfitVO() {
		setProfitIncomeTotal(new BigDecimal(0));
		setProfitOutcomeTotal(new BigDecimal(0));
		setRentDeviceIncome(new BigDecimal(0));
		setBuyNewDeviceIncome(new BigDecimal(0));
		setBuyOldDeviceIncome(new BigDecimal(0));
		setBuyInstallmentIncome(new BigDecimal(0));
		setInsuranceIncome(new BigDecimal(0));
		setArrearsDeviceIncome(new BigDecimal(0));
		setLossDeviceIncome(new BigDecimal(0));
		setReturnEndMoneyDeviceIncome(new BigDecimal(0));
		setReturnEndMoneyBatteryIncome(new BigDecimal(0));
		setRentBatteryIncome(new BigDecimal(0));
		setArrearsBatteryIncome(new BigDecimal(0));
		setPartsBuyIncome(new BigDecimal(0));
		setGoodsBuyIncome(new BigDecimal(0));
		setReturnRentDeviceOutcome(new BigDecimal(0));
		setReturnRentBatteryOutcome(new BigDecimal(0));
		setRentDeviceReferralOutcome(new BigDecimal(0));
		setBuyDeviceReferralOutcome(new BigDecimal(0));
		setRentBatteryReferralOutcome(new BigDecimal(0));
		setReturnPartsOutcome(new BigDecimal(0));
		setReturnGoodsOutcome(new BigDecimal(0));
		setProfitTotal(new BigDecimal(0));
	}

	/**
	 * 商户
	 */
	private Long merchantsId;

	/**
	 * 站点
	 */
	private Long siteId;

	/**
	 * 责任人
	 */
	private Long personLiable;

	/**
	 * 商户
	 */
	@ExcelProperty({"统计维度", "商户名称"})
	private String merchantsName;

	/**
	 * 站点
	 */
	@ExcelProperty({"统计维度", "服务点"})
	private String siteName;

	/**
	 * 责任人
	 */
	@ExcelProperty({"统计维度", "业务员"})
	private String personLiableName;

	/**
	 * 利润收入
	 */
	private BigDecimal profitIncomeTotal;

	/**
	 * 利润支出
	 */
	private BigDecimal profitOutcomeTotal;

	/**
	 * 用车租金
	 */
	@ExcelProperty({"利润收入", "用车租金(元)"})
	private BigDecimal rentDeviceIncome;

	/**
	 * 新车全款购
	 */
	@ExcelProperty({"利润收入", "新车全款购(元)"})
	private BigDecimal buyNewDeviceIncome;

	/**
	 * 旧车全款购
	 */
	@ExcelProperty({"利润收入", "旧车全款购(元)"})
	private BigDecimal buyOldDeviceIncome;

	/**
	 * 以租代购分期款
	 */
	@ExcelProperty({"利润收入", "以租代购分期款(元)"})
	private BigDecimal buyInstallmentIncome;

	/**
	 * 商户保障服务
	 */
	@ExcelProperty({"利润收入", "商户保障服务(元)"})
	private BigDecimal insuranceIncome;

	/**
	 * 车辆逾期费
	 */
	@ExcelProperty({"利润收入", "车辆逾期费(元)"})
	private BigDecimal arrearsDeviceIncome;

	/**
	 * 车辆损耗
	 */
	@ExcelProperty({"利润收入", "车辆损耗(元)"})
	private BigDecimal lossDeviceIncome;

	/**
	 * 还车尾款
	 */
	@ExcelProperty({"利润收入", "还车尾款(元)"})
	private BigDecimal returnEndMoneyDeviceIncome;

	/**
	 * 还电池尾款
	 */
	@ExcelProperty({"利润收入", "还电池尾款(元)"})
	private BigDecimal returnEndMoneyBatteryIncome;

	/**
	 * 租电池租金
	 */
	@ExcelProperty({"利润收入", "租电池租金(元)"})
	private BigDecimal rentBatteryIncome;

	/**
	 * 电池逾期
	 */
	@ExcelProperty({"利润收入", "电池逾期(元)"})
	private BigDecimal arrearsBatteryIncome;

	/**
	 * 配件收入
	 */
	@ExcelProperty({"利润收入", "配件收入(元)"})
	private BigDecimal partsBuyIncome;

	/**
	 * 骑手装备收入
	 */
	@ExcelProperty({"利润收入", "骑手装备收入(元)"})
	private BigDecimal goodsBuyIncome;

	/**
	 * 退车租金
	 */
	@ExcelProperty({"利润扣减", "退车租金(元)"})
	private BigDecimal returnRentDeviceOutcome;

	/**
	 * 退电池租金
	 */
	@ExcelProperty({"利润扣减", "退电池租金(元)"})
	private BigDecimal returnRentBatteryOutcome;

	/**
	 * 租车分润支出
	 */
	@ExcelProperty({"利润扣减", "租车分润支出(元)"})
	private BigDecimal rentDeviceReferralOutcome;

	/**
	 * 买车分润支出
	 */
	@ExcelProperty({"利润扣减", "买车分润支出(元)"})
	private BigDecimal buyDeviceReferralOutcome;

	/**
	 * 租电池分润支出
	 */
	@ExcelProperty({"利润扣减", "租电池分润支出(元)"})
	private BigDecimal rentBatteryReferralOutcome;

	/**
	 * 退配件
	 */
	@ExcelProperty({"利润扣减", "退配件(元)"})
	private BigDecimal returnPartsOutcome;

	/**
	 * 退骑手装备
	 */
	@ExcelProperty({"利润扣减", "退骑手装备(元)"})
	private BigDecimal returnGoodsOutcome;

	/**
	 * 利润总和
	 */
	@ExcelProperty({"利润扣减", "利润总和(元)"})
	private BigDecimal profitTotal;

}
