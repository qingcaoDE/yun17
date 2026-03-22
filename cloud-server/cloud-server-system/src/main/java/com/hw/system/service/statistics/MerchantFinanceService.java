package com.hw.system.service.statistics;

import cn.hutool.core.collection.ListUtil;
import com.aliyun.openservices.ons.shaded.commons.lang3.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hw.common.core.constants.entity.PublicConstants;
import com.hw.common.core.entity.common.MerchantsOfflineTran;
import com.hw.common.core.entity.common.MerchantsTransaction;
import com.hw.common.core.enums.merchants.MerchantsTypeEnum;
import com.hw.common.core.utils.datahandle.MerchantsTransactionUtil;
import com.hw.common.core.utils.date.DateUtil;
import com.hw.common.core.utils.export.ExcelUtil;
import com.hw.common.core.utils.verify.MoneyUtil;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.vo.statistics.MerchantFinanceVO;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @Description (商户财务service)
 * @PackageName com.hw.supere.service.statistics
 * @Classname MerchantFinanceService
 * @Author hewen
 * @Date 2023/4/1 0:13
 */
@Service
public class MerchantFinanceService {

	public TableDataInfo<MerchantFinanceVO> getList(String merchantsName,
	                                                Integer merchantsType,
	                                                String startTime,
	                                                String endTime,
	                                                Integer payType,
	                                                int pageNum,
	                                                int pageSize) {
		TableDataInfo<MerchantFinanceVO> dataInfo = new TableDataInfo<>();
		if (payType != MerchantsTransaction.PAY_TYPE_ALI && payType == MerchantsTransaction.PAY_TYPE_WX) {
			dataInfo.error("请输入正确的支付类型");
		}
		try {
			//先行查询商户列表
			List<MerchantFinanceVO> data = dataInfo.getData();
			if (data.size() == 0) {
				return dataInfo.success();
			}
			//1000条数据为界限 手动分割处理批量数据
			if (data.size() > 1000) {
				List<List<MerchantFinanceVO>> partition = ListUtil.partition(data, 1000);
				for (List<MerchantFinanceVO> voList : partition) {
					handleData(startTime, endTime, payType, voList);
				}
			} else {
				handleData(startTime, endTime, payType, data);
			}
			return dataInfo.success();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dataInfo.error();
	}

	private void handleData(String startTime, String endTime, Integer payType, List<MerchantFinanceVO> voList) {
		setDefaultValue(voList);
		LambdaQueryWrapper<MerchantsTransaction> wrapper = new LambdaQueryWrapper<>();
		wrapper.select(
				MerchantsTransaction::getTransactionItem,
				MerchantsTransaction::getTransactionActionType,
				MerchantsTransaction::getMerchantsAccountPk,
				MerchantsTransaction::getUseType,
				MerchantsTransaction::getTransactionAmount,
				MerchantsTransaction::getRateAmount
		);
		wrapper.eq(MerchantsTransaction::getTransactionStatus, MerchantsTransaction.TRANSACTION_STATUS_SUCCESS);
		//区分支付宝和微信
		wrapper.eq(MerchantsTransaction::getPayType, payType);
		//对应商户账号id组
		wrapper.in(MerchantsTransaction::getMerchantsAccountPk, voList.stream().map(MerchantFinanceVO::getMerchantsAccountId).collect(Collectors.toList()));
		if (StringUtils.isNotBlank(startTime) && StringUtils.isNotBlank(endTime)) {
			wrapper.between(MerchantsTransaction::getCreateTime, DateUtil.getStartTime(startTime), DateUtil.getEndTime(endTime));
		}
		//查询到所有成功交易
		List<MerchantsTransaction> merchantsTransactionList = new ArrayList<>();
		//按照商户id对筛选出来的数据进行第一步分组 进入各自任务组赋值数据
		Map<Long, List<MerchantsTransaction>> collect = merchantsTransactionList.stream().collect(Collectors.groupingBy(MerchantsTransaction::getMerchantsAccountPk));
		//处理交易数据
		ProcessingTransactionData(voList, collect);
		//商户id组
		List<Long> merchantsIds = voList.stream().map(MerchantFinanceVO::getMerchantsId).collect(Collectors.toList());
		//银行账户收入  ---商户交易
		LambdaQueryWrapper<MerchantsOfflineTran> eqed = new LambdaQueryWrapper<>();
		eqed.eq(MerchantsOfflineTran::getReviewStatus, MerchantsOfflineTran.REVIEW_STATUS_SUCCESS);
		eqed.eq(MerchantsOfflineTran::getTranType, MerchantsOfflineTran.TRAN_TYPE_IN);
		eqed.in(MerchantsOfflineTran::getMerchantsId, merchantsIds);
		if (StringUtils.isNotBlank(startTime) && StringUtils.isNotBlank(endTime)) {
			eqed.between(MerchantsOfflineTran::getCreateTime,
					DateUtil.getStartTime(startTime), DateUtil.getEndTime(endTime));
		}
		List<MerchantsOfflineTran> merchantsOfflineTranList = new ArrayList<>();

		//银行账户收入按照商户id分组
		Map<Long, List<MerchantsOfflineTran>> collect1 = merchantsOfflineTranList.stream().collect(Collectors.groupingBy(MerchantsOfflineTran::getMerchantsId));
		for (MerchantFinanceVO vo : voList) {
			List<MerchantsOfflineTran> list = collect1.get(vo.getMerchantsId());
			if (list == null) {
				continue;
			}
			Long bakFeeIncome = list.stream()
					.mapToLong(merchantsOfflineTran ->
							Optional.ofNullable(merchantsOfflineTran.getTranAmount()).isPresent() ? merchantsOfflineTran.getTranAmount() : 0L).sum();
			vo.setBakFeeIncome(MoneyUtil.divide100(bakFeeIncome));
		}
		//赋值余额
		setVOBalance(voList);
		//赋值结算金额
		setVOSettlementMoney(voList);
	}

	private void setVOBalance(List<MerchantFinanceVO> voList) {
		for (MerchantFinanceVO vo : voList) {
			vo.setBalance(MoneyUtil.divide100(vo.getBalance().longValue()));
		}
	}

	private void setVOSettlementMoney(List<MerchantFinanceVO> voList) {
		for (MerchantFinanceVO vo : voList) {
			//租金收入+全款购收入+以租代购分期款+充值收入+商户保障服务收入+逾期收入+损耗收入+押金收入+违章罚款金额+
			// 处理违章服务费+还车尾款收入+还电池尾款收入+租电池租金收入+寻车费收入+寻电池费收入+银行打款收入）—
			// （退租金支出+退押金支出+推荐有奖支出+用车分润支出+电池分润支出+技术服务费支出+提现支出+取车佣金支出+还车佣金支出+电池提报支出
			BigDecimal add = vo.getRentIncome().add(vo.getFullPaymentIncome()).add(vo.getFqFeeIncome())
					.add(vo.getRechargeIncome()).add(vo.getMerchantServicesIncome())
					.add(vo.getDelayFeeIncome()).add(vo.getLossIncome())
					.add(vo.getDepositIncome()).add(vo.getReturnTrafficIncome())
					.add(vo.getReturnTrafficServiceIncome()).add(vo.getReturnEndIncome())
					.add(vo.getReturnBatteryEndIncome()).add(vo.getRentBatteryIncome())
					.add(vo.getFindMoneyIncome()).add(vo.getFindBatteryMoneyIncome())
					.add(vo.getPartsIncome()).add(vo.getPartsEquipmentIncome())
					.add(vo.getUserDefinedIncome())
					.add(vo.getBakFeeIncome());

			BigDecimal reduce = vo.getLongRentExpenditure().add(vo.getDepositExpenditure())
					.add(vo.getRecommendExpenditure()).add(vo.getShareExpenditure())
					.add(vo.getBatteryShareExpenditure())
					.add(vo.getServiceChargeExpenditure()).add(vo.getWithdrawalExpenditure())
					.add(vo.getChannelGetExpenditure()).add(vo.getChannelReturnExpenditure())
					.add(vo.getPartsExpenditure()).add(vo.getPartsEquipmentExpenditure())
					.add(vo.getBatteryCommissionExpenditure());
			vo.setSettlementMoney(add.subtract(reduce));
		}
	}

	//设置默认值
	private void setDefaultValue(List<MerchantFinanceVO> voList) {
		for (MerchantFinanceVO vo : voList) {
			vo.setMerchantsTypeName(MerchantsTypeEnum.getName(vo.getMerchantsType()));
			vo.setRentIncome(new BigDecimal(0));
			vo.setFullPaymentIncome(new BigDecimal(0));
			vo.setFqFeeIncome(new BigDecimal(0));
			vo.setRechargeIncome(new BigDecimal(0));
			vo.setMerchantServicesIncome(new BigDecimal(0));
			vo.setDelayFeeIncome(new BigDecimal(0));
			vo.setLossIncome(new BigDecimal(0));
			vo.setDepositIncome(new BigDecimal(0));
			vo.setReturnTrafficIncome(new BigDecimal(0));
			vo.setReturnTrafficServiceIncome(new BigDecimal(0));
			vo.setReturnEndIncome(new BigDecimal(0));
			vo.setReturnBatteryEndIncome(new BigDecimal(0));
			vo.setRentBatteryIncome(new BigDecimal(0));
			vo.setFindMoneyIncome(new BigDecimal(0));
			vo.setFindBatteryMoneyIncome(new BigDecimal(0));
			vo.setBakFeeIncome(new BigDecimal(0));
			vo.setPhoneCardDistributionIncome(new BigDecimal(0));
			vo.setPartsIncome(new BigDecimal(0));
			vo.setPartsEquipmentIncome(new BigDecimal(0));
			vo.setUserDefinedIncome(new BigDecimal(0));
			vo.setLongRentExpenditure(new BigDecimal(0));
			vo.setDepositExpenditure(new BigDecimal(0));
			vo.setRecommendExpenditure(new BigDecimal(0));
			vo.setShareExpenditure(new BigDecimal(0));
			vo.setBatteryShareExpenditure(new BigDecimal(0));
			vo.setServiceChargeExpenditure(new BigDecimal(0));
			vo.setWithdrawalExpenditure(new BigDecimal(0));
			vo.setChannelGetExpenditure(new BigDecimal(0));
			vo.setChannelReturnExpenditure(new BigDecimal(0));
			vo.setBatteryOutExpenditure(new BigDecimal(0));
			vo.setBatteryCommissionExpenditure(new BigDecimal(0));
			vo.setPhoneCardGeneralizationOut(new BigDecimal(0));
			vo.setPartsExpenditure(new BigDecimal(0));
			vo.setPartsEquipmentExpenditure(new BigDecimal(0));
			vo.setSettlementMoney(new BigDecimal(0));
			vo.setBalance(new BigDecimal(0));
		}
	}

	/**
	 * @Description (处理交易数据)
	 * @Date 2023/4/1 1:11
	 * @param voList
	 * @param collect
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	private void ProcessingTransactionData(List<MerchantFinanceVO> voList, Map<Long, List<MerchantsTransaction>> collect) {
		for (MerchantFinanceVO vo : voList) {
			List<MerchantsTransaction> merchantsTransactions = collect.get(vo.getMerchantsAccountId());
			if (merchantsTransactions == null) {
				continue;
			}
			//所有收入
			List<MerchantsTransaction> incomeList = MerchantsTransactionUtil
					.getByTransactionActionType(merchantsTransactions, MerchantsTransaction.TRANSACTION_ACTION_TYPE_IN);
			//所有车辆收入
			List<MerchantsTransaction> deviceIncomeList = MerchantsTransactionUtil
					.getByUseType(incomeList, PublicConstants.USE_TYPE_DEVICE);
			//所有电池收入
			List<MerchantsTransaction> batteryIncomeList = MerchantsTransactionUtil
					.getByUseType(incomeList, PublicConstants.USE_TYPE_BATTERY);
			//所有电话卡收入
			List<MerchantsTransaction> phoneCardIncomeList = MerchantsTransactionUtil
					.getByUseType(incomeList, PublicConstants.USE_TYPE_PHONE_CARD);
			//所有支出 Expenditure
			List<MerchantsTransaction> expenditureList = MerchantsTransactionUtil
					.getByTransactionActionType(merchantsTransactions, MerchantsTransaction.TRANSACTION_ACTION_TYPE_OUT);
			//所有车辆支出
			List<MerchantsTransaction> deviceExpenditureList = MerchantsTransactionUtil
					.getByUseType(expenditureList, PublicConstants.USE_TYPE_DEVICE);
			//所有电池支出
			List<MerchantsTransaction> batteryExpenditureList = MerchantsTransactionUtil
					.getByUseType(expenditureList, PublicConstants.USE_TYPE_BATTERY);
			//所有电话卡支出
			List<MerchantsTransaction> phoneCardExpenditureList = MerchantsTransactionUtil
					.getByUseType(expenditureList, PublicConstants.USE_TYPE_PHONE_CARD);
			//长租总收入
			Long longRentIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_INSTALMENT);
			vo.setRentIncome(MoneyUtil.divide100(longRentIncome));
			//全款购收入
			Long longFullPaymentIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_SELL);
			vo.setFullPaymentIncome(MoneyUtil.divide100(longFullPaymentIncome));
			//分期总收入
			Long fqFeeIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_BUY_INSTALMENT);
			vo.setFqFeeIncome(MoneyUtil.divide100(fqFeeIncome));
			//商户充值收入
			Long rechargeIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_RECHARGE);
			vo.setRechargeIncome(MoneyUtil.divide100(rechargeIncome));
			//商户保障服务
			Long merchantServicesIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_INSURANCE);
			vo.setMerchantServicesIncome(MoneyUtil.divide100(merchantServicesIncome));
			//逾期费用
			Long delayFeeIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_ARREARS);
			vo.setDelayFeeIncome(MoneyUtil.divide100(delayFeeIncome));
			//损耗收入
			Long lossIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_LOSS);
			vo.setLossIncome(MoneyUtil.divide100(lossIncome));
			//押金收入
			Long depositIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_DEPOSIT);
			vo.setDepositIncome(MoneyUtil.divide100(depositIncome));
			//违章费用
			Long returnTrafficIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_RETURN_TRAFFIC);
			vo.setReturnTrafficIncome(MoneyUtil.divide100(returnTrafficIncome));
			//违章服务费用
			Long returnTrafficServiceIncome = deviceIncomeList.stream().filter(e -> e.getTransactionItem() ==
							MerchantsTransaction.ITEM_RETURN_TRAFFIC)
					.mapToLong(e ->
							e.getRateAmount() != null ? e.getRateAmount() : 0L).sum();
			vo.setReturnTrafficServiceIncome(MoneyUtil.divide100(returnTrafficServiceIncome));
			//还车尾款
			Long returnEndIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_RETURN_END_MONEY);
			vo.setReturnEndIncome(MoneyUtil.divide100(returnEndIncome));
			//还电池尾款
			Long returnBatteryEndIncome = MerchantsTransactionUtil.getItemMoneyTotal(batteryIncomeList, MerchantsTransaction.ITEM_RETURN_END_MONEY);
			vo.setReturnBatteryEndIncome(MoneyUtil.divide100(returnBatteryEndIncome));
			//租电池租金收入
			Long rentBatteryIncome = MerchantsTransactionUtil.getItemMoneyTotal(batteryIncomeList, MerchantsTransaction.ITEM_INSTALMENT);
			vo.setRentBatteryIncome(MoneyUtil.divide100(rentBatteryIncome));
			//寻车费收入
			Long findMoneyIncome = MerchantsTransactionUtil.getItemMoneyTotal(deviceIncomeList, MerchantsTransaction.ITEM_FIND);
			vo.setFindMoneyIncome(MoneyUtil.divide100(findMoneyIncome));
			//寻电池费收入
			Long findBatteryMoneyIncome = MerchantsTransactionUtil.getItemMoneyTotal(batteryIncomeList, MerchantsTransaction.ITEM_FIND);
			vo.setFindBatteryMoneyIncome(MoneyUtil.divide100(findBatteryMoneyIncome));
			//电话卡分销佣金收入
			Long phoneCardDistributionIncome = MerchantsTransactionUtil.getItemMoneyTotal(phoneCardIncomeList, MerchantsTransaction.ITEM_PHONE_CARD_DISTRIBUTION_COMMISSION);
			vo.setPhoneCardDistributionIncome(MoneyUtil.divide100(phoneCardDistributionIncome));
			//配件收入
			Long partsIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_SHOP_ACCESSORY);
			vo.setPartsIncome(MoneyUtil.divide100(partsIncome));
			//骑手装备收入
			Long partsEquipmentIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_SHOP);
			vo.setPartsEquipmentIncome(MoneyUtil.divide100(partsEquipmentIncome));
			//用户自定义缴费收入
			Long userDefinedIncome = MerchantsTransactionUtil.getItemMoneyTotal(incomeList, MerchantsTransaction.ITEM_USER_DEFINED);
			vo.setUserDefinedIncome(MoneyUtil.divide100(userDefinedIncome));
			//退租金
			Long longRentExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(expenditureList, MerchantsTransaction.ITEM_INSTALMENT);
			vo.setLongRentExpenditure(MoneyUtil.divide100(longRentExpenditure));
			//退押金
			Long depositExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(expenditureList, MerchantsTransaction.ITEM_DEPOSIT);
			vo.setDepositExpenditure(MoneyUtil.divide100(depositExpenditure));
			//推荐有奖
			Long recommendExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(deviceExpenditureList, MerchantsTransaction.ITEM_RECOMMEND);
			vo.setRecommendExpenditure(MoneyUtil.divide100(recommendExpenditure));
			//用车分润支出
			Long shareExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(deviceExpenditureList, MerchantsTransaction.ITEM_SHARE);
			vo.setShareExpenditure(MoneyUtil.divide100(shareExpenditure));
			//电池分润支出
			Long batteryShareExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(batteryExpenditureList, MerchantsTransaction.ITEM_SHARE);
			vo.setBatteryShareExpenditure(MoneyUtil.divide100(batteryShareExpenditure));
			//技术服务费支出
			Long serviceChargeExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(expenditureList, MerchantsTransaction.ITEM_SERVICE_CHARGE);
			vo.setServiceChargeExpenditure(MoneyUtil.divide100(serviceChargeExpenditure));
			//提现支出
			Long withdrawalExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(deviceExpenditureList, MerchantsTransaction.ITEM_WITHDRAWAL);
			vo.setWithdrawalExpenditure(MoneyUtil.divide100(withdrawalExpenditure));
			//取车佣金支出
			Long channelGetExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(deviceExpenditureList, MerchantsTransaction.ITEM_CHANNEL_GET);
			vo.setChannelGetExpenditure(MoneyUtil.divide100(channelGetExpenditure));
			//还车佣金支出
			Long channelReturnExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(deviceExpenditureList, MerchantsTransaction.ITEM_CHANNEL_RETURN);
			vo.setChannelReturnExpenditure(MoneyUtil.divide100(channelReturnExpenditure));
			//电池提报支出
			Long batteryOutExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(batteryExpenditureList, MerchantsTransaction.ITEM_BATTERY_OUT);
			vo.setBatteryOutExpenditure(MoneyUtil.divide100(batteryOutExpenditure));
			//电池佣金支出
			Long batteryCommissionExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(batteryExpenditureList, MerchantsTransaction.ITEM_RECOMMEND);
			vo.setBatteryCommissionExpenditure(MoneyUtil.divide100(batteryCommissionExpenditure));
			//电话卡推广佣金支出
			Long phoneCardGeneralizationOut = MerchantsTransactionUtil.getItemMoneyTotal(phoneCardExpenditureList, MerchantsTransaction.ITEM_PHONE_CARD_PROMOTION_COMMISSION);
			vo.setPhoneCardGeneralizationOut(MoneyUtil.divide100(phoneCardGeneralizationOut));
			//配件支出
			Long partsExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(expenditureList, MerchantsTransaction.ITEM_SHOP_ACCESSORY);
			vo.setPartsExpenditure(MoneyUtil.divide100(partsExpenditure));
			//骑手装备支出
			Long partsEquipmentExpenditure = MerchantsTransactionUtil.getItemMoneyTotal(expenditureList, MerchantsTransaction.ITEM_SHOP);
			vo.setPartsEquipmentExpenditure(MoneyUtil.divide100(partsEquipmentExpenditure));
		}
	}

	public void exportData(String merchantsName, Integer merchantsType, String startTime, String endTime,
	                       Integer payType, int pageNum, int pageSize,
	                       HttpServletResponse response) {
		TableDataInfo<MerchantFinanceVO> dataInfo = getList(merchantsName, merchantsType, startTime, endTime, payType, pageNum, pageSize);
		if (dataInfo.isSuccess() && dataInfo.getData().size() > 0) {
			String name = "";
			if (payType == MerchantsTransaction.PAY_TYPE_ALI) {
				name = "商户财务支付宝财务统计";
			}
			if (payType == MerchantsTransaction.PAY_TYPE_WX) {
				name = "商户财务微信财务统计";
			}
			ExcelUtil.autoExport(response, name, dataInfo.getData());
		}
	}

}
