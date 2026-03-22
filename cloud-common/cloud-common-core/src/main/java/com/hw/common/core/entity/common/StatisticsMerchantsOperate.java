package com.hw.common.core.entity.common;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Description 商户运营统计
 * @PackageName com.hw.core.entity.statistics;
 * @Classname StatisticsMerchantsOperate
 * @Author hewen
 * @Date 2023-08-16 10:23 
 */
@Data
@TableName("t_statistics_merchants_operate")
public class StatisticsMerchantsOperate implements Serializable {

	private static final long serialVersionUID = 6675400792850295253L;

	public StatisticsMerchantsOperate(){
		setRentIncome(new BigDecimal(0));
		setFqFeeIncome(new BigDecimal(0));
		setFullPaymentIncome(new BigDecimal(0));
		setMerchantServicesIncome(new BigDecimal(0));
		setLossIncome(new BigDecimal(0));
		setDepositIncome(new BigDecimal(0));
		setReturnEndIncome(new BigDecimal(0));
		setFindMoneyIncome(new BigDecimal(0));
		setRechargeIncome(new BigDecimal(0));
		setDelayFeeIncome(new BigDecimal(0));
		setBatteryDelayFeeIncome(new BigDecimal(0));
		setReturnTrafficIncome(new BigDecimal(0));
		setReturnTrafficServiceIncome(new BigDecimal(0));
		setBatteryRentIncome(new BigDecimal(0));
		setReturnBatteryEndIncome(new BigDecimal(0));
		setPartsIncome(new BigDecimal(0));
		setPartsEquipmentIncome(new BigDecimal(0));
		setPhoneCardDistributionIncome(new BigDecimal(0));
		setUserDefinedIncome(new BigDecimal(0));
		setPhoneCardGeneralizationExpenditure(new BigDecimal(0));
		setPartsExpenditure(new BigDecimal(0));
		setPartsEquipmentExpenditure(new BigDecimal(0));
		setDepositExpenditure(new BigDecimal(0));
		setShareExpenditure(new BigDecimal(0));
		setLongRentExpenditure(new BigDecimal(0));
		setServiceChargeExpenditure(new BigDecimal(0));
		setChannelGetExpenditure(new BigDecimal(0));
		setBatteryCommissionExpenditure(new BigDecimal(0));
		setRecommendExpenditure(new BigDecimal(0));
		setBatteryShareExpenditure(new BigDecimal(0));
		setWithdrawalExpenditure(new BigDecimal(0));
		setSettlementMoney(new BigDecimal(0));
		setWorkOrderIng(0);
		setWorkOrderTimeoutIng(0);
		setWorkOrderFinish(0);
		setWorkOrderFinishTimeout(0);
		setWorkOrderEndNotFinish(0);
		setWorkOrderAll(0);
	}

	@TableId(value = "id", type = IdType.AUTO)
	private Long id;

	/**
	 * 商户id
	 */
	@TableField("merchants_id")
	private Long merchantsId;

	/**
	 * 业务员
	 */
	@TableField("salesman")
	private Long salesman;

	/**
	 * 创建时间
	 */
	@TableField("create_time")
	private Date createTime;

	/**
	 * 时间数字
	 */
	@TableField("end_day")
	private Integer endDay;

	/**
	 * 新租数
	 */
	@TableField("rent_new")
	private Integer rentNew;

	/**
	 * 退租数
	 */
	@TableField("rent_out")
	private Integer rentOut;

	/**
	 * 在租车辆数
	 */
	@TableField("rent")
	private Integer rent;

	/**
	 * 新增以租代购数
	 */
	@TableField("stages_new")
	private Integer stagesNew;

	/**
	 * 以租代购退租数
	 */
	@TableField("stages_out")
	private Integer stagesOut;

	/**
	 * 在以租代购总数
	 */
	@TableField("stages")
	private Integer stages;

	/**
	 * 新增销售数
	 */
	@TableField("sell_new")
	private Integer sellNew;

	/**
	 * 总销售数
	 */
	@TableField("sell")
	private Integer sell;

	/**
	 * 新增丢失数
	 */
	@TableField("lose_new")
	private Integer loseNew;

	/**
	 * 总丢失数
	 */
	@TableField("lose")
	private Integer lose;

	/**
	 * 新增报废车辆数
	 */
	@TableField("scrap_new")
	private Integer scrapNew;

	/**
	 * 总报废车辆数
	 */
	@TableField("scrap")
	private Integer scrap;

	/**
	 * 闲置数
	 */
	@TableField("free")
	private Integer free;

	/**
	 * 当天外调车辆数
	 */
	@TableField("allot_new")
	private Integer allotNew;

	/**
	 * 总外调车辆数
	 */
	@TableField("allot")
	private Integer allot;

	/**
	 * 新增待盘点数
	 */
	@TableField("check_new")
	private Integer checkNew;

	/**
	 * 已盘点数
	 */
	@TableField("check_end")
	private Integer checkEnd;

	/**
	 * 总待盘点数
	 */
	@TableField("check_all")
	private Integer checkAll;

	/**
	 * 新增租车逾期数
	 */
	@TableField("overdue_rent_new")
	private Integer overdueRentNew;

	/**
	 * 处理租车逾期数
	 */
	@TableField("overdue_rent_end")
	private Integer overdueRentEnd;

	/**
	 * 现有租车逾期数
	 */
	@TableField("overdue_rent")
	private Integer overdueRent;

	/**
	 * 新增以租代购车逾期数
	 */
	@TableField("overdue_stages_new")
	private Integer overdueStagesNew;

	/**
	 * 处理以租代购车逾期数
	 */
	@TableField("overdue_stages_end")
	private Integer overdueStagesEnd;

	/**
	 * 现有以租代购车逾期数
	 */
	@TableField("overdue_stages")
	private Integer overdueStages;

	/**
	 * 新增欠费用户数
	 */
	@TableField("arrears_new")
	private Integer arrearsNew;

	/**
	 * 处理欠费用户数
	 */
	@TableField("arrears_end")
	private Integer arrearsEnd;

	/**
	 * 现有欠费用户数
	 */
	@TableField("arrears")
	private Integer arrears;

	/**
	 * 电池新租数
	 */
	@TableField("battery_rent_new")
	private Integer batteryRentNew;

	/**
	 * 电池退租数
	 */
	@TableField("battery_rent_out")
	private Integer batteryRentOut;

	/**
	 * 电池在租数
	 */
	@TableField("battery_rent")
	private Integer batteryRent;

	/**
	 * 新增电池逾期数
	 */
	@TableField("battery_overdue_rent_new")
	private Integer batteryOverdueRentNew;

	/**
	 * 处理电池逾期数
	 */
	@TableField("battery_overdue_rent_end")
	private Integer batteryOverdueRentEnd;

	/**
	 * 现有电池逾期数
	 */
	@TableField("battery_overdue_rent")
	private Integer batteryOverdueRent;

	/**
	 * 租金收入
	 */
	@TableField("rent_income")
	private BigDecimal rentIncome;

	/**
	 * 以租代购收入
	 */
	@TableField("fq_fee_income")
	private BigDecimal fqFeeIncome;

	/**
	 * 全款购收入
	 */
	@TableField("full_payment_income")
	private BigDecimal fullPaymentIncome;

	/**
	 * 商户保障服务
	 */
	@TableField("merchant_services_income")
	private BigDecimal merchantServicesIncome;

	/**
	 * 损耗
	 */
	@TableField("loss_income")
	private BigDecimal lossIncome;

	/**
	 * 押金
	 */
	@TableField("deposit_income")
	private BigDecimal depositIncome;

	/**
	 * 还车尾款
	 */
	@TableField("return_end_income")
	private BigDecimal returnEndIncome;

	/**
	 * 寻车费
	 */
	@TableField("find_money_income")
	private BigDecimal findMoneyIncome;

	/**
	 * 充值
	 */
	@TableField("recharge_income")
	private BigDecimal rechargeIncome;

	/**
	 * 用车逾期费
	 */
	@TableField("delay_fee_income")
	private BigDecimal delayFeeIncome;

	/**
	 * 电池逾期费
	 */
	@TableField("battery_delay_fee_income")
	private BigDecimal batteryDelayFeeIncome;

	/**
	 * 违章处罚金额
	 */
	@TableField("return_traffic_income")
	private BigDecimal returnTrafficIncome;

	/**
	 * 处理违章服务
	 */
	@TableField("return_traffic_service_income")
	private BigDecimal returnTrafficServiceIncome;

	/**
	 * 电池租金收入
	 */
	@TableField("battery_rent_income")
	private BigDecimal batteryRentIncome;

	/**
	 * 还电池尾款收入
	 */
	@TableField("return_battery_end_income")
	private BigDecimal returnBatteryEndIncome;

	/**
	 * 配件收入
	 */
	private BigDecimal partsIncome;

	/**
	 * 骑手装备收入
	 */
	private BigDecimal partsEquipmentIncome;

	/**
	 * 电话卡分销佣金收入
	 */
	private BigDecimal phoneCardDistributionIncome;

	/**
	 * 用户自定义缴费收入
	 */
	private BigDecimal userDefinedIncome;
	
	/**
	 * 电话卡推广佣金支出
	 */
	private BigDecimal phoneCardGeneralizationExpenditure;

	/**
	 * 配件支出
	 */
	private BigDecimal partsExpenditure;

	/**
	 * 骑手装备支出
	 */
	private BigDecimal partsEquipmentExpenditure;

	/**
	 * 退押金支出
	 */
	@TableField("deposit_expenditure")
	private BigDecimal depositExpenditure;

	/**
	 * 用车分润支出
	 */
	@TableField("share_expenditure")
	private BigDecimal shareExpenditure;

	/**
	 * 退租金支出
	 */
	@TableField("long_rent_expenditure")
	private BigDecimal longRentExpenditure;

	/**
	 * 技术服务费支出
	 */
	@TableField("service_charge_expenditure")
	private BigDecimal serviceChargeExpenditure;

	/**
	 * 取车佣金支出
	 */
	@TableField("channel_get_expenditure")
	private BigDecimal channelGetExpenditure;

	/**
	 * 电池佣金支出
	 */
	@TableField("battery_commission_expenditure")
	private BigDecimal batteryCommissionExpenditure;

	/**
	 * 推荐有奖支出
	 */
	@TableField("recommend_expenditure")
	private BigDecimal recommendExpenditure;

	/**
	 * 电池分润支出
	 */
	@TableField("battery_share_expenditure")
	private BigDecimal batteryShareExpenditure;

	/**
	 * 提现支出
	 */
	@TableField("withdrawal_expenditure")
	private BigDecimal withdrawalExpenditure;

	/**
	 * 结算金额
	 */
	@TableField("settlement_money")
	private BigDecimal settlementMoney;

	/**
	 * 新增有效合作伙伴（30天内有成功推荐）
	 */
	@TableField("cooperation_partner_new")
	private Integer cooperationPartnerNew;

	/**
	 * 失效合作伙伴
	 */
	@TableField("cooperation_partner_out")
	private Integer cooperationPartnerOut;

	/**
	 * 总合作伙伴
	 */
	@TableField("cooperation_partner")
	private Integer cooperationPartner;

	/**
	 * 未超时进行中
	 */
	@TableField("work_order_ing")
	private Integer workOrderIng;

	/**
	 * 延期进行中
	 */
	@TableField("work_order_timeout_ing")
	private Integer workOrderTimeoutIng;

	/**
	 * 正常完成
	 */
	@TableField("work_order_finish")
	private Integer workOrderFinish;

	/**
	 * 超时完成
	 */
	@TableField("work_order_finish_timeout")
	private Integer workOrderFinishTimeout;

	/**
	 * 结束，未完成
	 */
	@TableField("work_order_end_not_finish")
	private Integer workOrderEndNotFinish;

	/**
	 * 所有工单数
	 */
	@TableField("work_order_all")
	private Integer workOrderAll;

	/**
	 * 完成率
	 */
	@TableField("work_order_finish_rate")
	private String workOrderFinishRate;

}
