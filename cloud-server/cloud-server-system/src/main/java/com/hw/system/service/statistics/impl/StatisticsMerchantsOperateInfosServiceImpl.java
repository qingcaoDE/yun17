package com.hw.system.service.statistics.impl;

import com.alibaba.fastjson.JSONArray;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.constants.entity.PublicConstants;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.entity.common.PackageInfo;
import com.hw.common.core.entity.common.CooperationPartner;
import com.hw.common.core.entity.common.MerchantsTransaction;
import com.hw.common.core.entity.common.UserOrder;
import com.hw.common.core.entity.common.StatisticsMerchantsOperateInfos;
import com.hw.common.core.utils.date.DateUtils;
import com.hw.common.core.vo.device.ReturnDeviceVO;
import com.hw.common.core.vo.merchants.MerchantsTransactionVO;
import com.hw.common.core.vo.order.UserOrderVo;
import com.hw.system.mapper.common.StatisticsMerchantsOperateInfosMapper;
import com.hw.system.service.statistics.StatisticsMerchantsOperateInfosService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Description 商户运营统计service实现类
 * @PackageName com.hw.system.service.statistics.impl
 * @Classname StatisticsMerchantsOperateServiceImpl
 * @Author hewen
 * @Date 2023/8/16 10:26
 */
@Service
@Slf4j
public class StatisticsMerchantsOperateInfosServiceImpl
		extends ServiceImpl<StatisticsMerchantsOperateInfosMapper, StatisticsMerchantsOperateInfos>
		implements StatisticsMerchantsOperateInfosService {

	public static final Long SALESMAN_TOTAL = -1L;

	private static final List<String> FIELDS = new ArrayList<>(Arrays.asList("rentNewIds",
			"rentOutIds", "stagesNewIds", "stagesOutIds", "sellNewIds", "loseNewIds", "scrapNewIds",
			"scrapIds", "freeIds", "batteryRentNewIds", "batteryRentOutIds", "rentIncomeIds", "fqFeeIncomeIds",
			"fullPaymentIncomeIds", "merchantServicesIncomeIds", "lossIncomeIds", "depositIncomeIds", "returnEndIncomeIds",
			"findMoneyIncomeIds", "rechargeIncomeIds", "delayFeeIncomeIds", "batteryDelayFeeIncomeIds", "returnTrafficIncomeIds",
			"returnTrafficServiceIncomeIds", "batteryRentIncomeIds", "returnBatteryEndIncomeIds", "depositExpenditureIds",
			"shareExpenditureIds", "channelGetExpenditureIds", "recommendExpenditureIds", "batteryShareExpenditureIds",
			"cooperationPartnerNewIds", "cooperationPartnerOutIds"));

	@Override
	public void handleHistory(Merchants merchants) {
		// 查询所有业务员信息
		List<CooperationPartner> partnerList = new ArrayList<>();
		// 处理订单
		List<UserOrder> orderList = new ArrayList<>();
		Map<Long, Map<Long, List<StatisticsMerchantsOperateInfosService>>> map = new HashMap<>();
	}

	@Override
	public void handleNewUserOrder(List<UserOrderVo> orderList, Date date, List<StatisticsMerchantsOperateInfos> infosList) {
		try {
			if (CollectionUtils.isEmpty(orderList)) {
				return;
			}
			Integer dateInt = getDateInt(date);
			Map<Integer, List<UserOrderVo>> listMap = orderList.stream().collect(Collectors.groupingBy(UserOrderVo::getPackageType));
			// 租车订单
			List<UserOrderVo> rentOrders = listMap.get(PackageInfo.PACKAGE_TYPE_LONG_RENT);
			newOrderCollect(rentOrders, dateInt, infosList, "rentNewIds", String.class);
			// 分期购订单
			List<UserOrderVo> stagesOrders = listMap.get(PackageInfo.PACKAGE_TYPE_BY_STAGES);
			newOrderCollect(stagesOrders, dateInt, infosList, "stagesNewIds", String.class);
			// 出售订单
			List<UserOrderVo> sellOrders = listMap.get(PackageInfo.PACKAGE_TYPE_BUY);
			newOrderCollect(sellOrders, dateInt, infosList, "sellNewIds", String.class);
			// 电池订单
			List<UserOrderVo> batteryOrders = listMap.get(PackageInfo.PACKAGE_TYPE_BATTERY_RENT);
			newOrderCollect(batteryOrders, dateInt, infosList, "batteryRentNewIds", String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void handleReturn(List<ReturnDeviceVO> returnList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList) {
		try {
			if (CollectionUtils.isEmpty(returnList)) {
				return;
			}
			Integer dateInt = getDateInt(date);
			Map<Integer, List<ReturnDeviceVO>> listMap = returnList.stream().collect(Collectors.groupingBy(ReturnDeviceVO::getPackageType));
			List<ReturnDeviceVO> devicesRent = listMap.get(PackageInfo.PACKAGE_TYPE_LONG_RENT);
			newReturnCollect(devicesRent, dateInt, operateInfosList, "rentOutIds", String.class);

			List<ReturnDeviceVO> devicesStages = listMap.get(PackageInfo.PACKAGE_TYPE_BY_STAGES);
			newReturnCollect(devicesStages, dateInt, operateInfosList, "stagesOutIds", String.class);

			List<ReturnDeviceVO> batteries = listMap.get(PackageInfo.PACKAGE_TYPE_BATTERY_RENT);
			newReturnCollect(batteries, dateInt, operateInfosList, "batteryRentOutIds", String.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void handleDevice(List<Device> deviceList, Date date,
	                         List<StatisticsMerchantsOperateInfos> operateInfosList) {
		try {
			if (CollectionUtils.isEmpty(deviceList)) {
				return;
			}
			Integer dateInt = getDateInt(date);
			Map<Integer, List<Device>> listMap = deviceList.stream().collect(Collectors.groupingBy(Device::getStatus));
			List<Device> devicesLost = listMap.get(Device.STATUS_LOST);
			newDeviceCollect(devicesLost, dateInt, operateInfosList, "loseNewIds", String.class);
			List<Device> devicesScrap = listMap.get(Device.STATUS_SCRAP);
			newDeviceCollect(devicesScrap, dateInt, operateInfosList, "scrapNewIds", String.class);
			List<Device> devicesFree = listMap.get(Device.STATUS_OK);
			if (CollectionUtils.isNotEmpty(devicesFree)) {
				devicesFree = devicesFree.stream().filter(d -> d.getUseStatus().equals(Device.DEVICE_UN_USE)).collect(Collectors.toList());
				newDeviceCollect(devicesFree, dateInt, operateInfosList, "freeIds", String.class);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void handleTransaction(List<MerchantsTransactionVO> merchantsTransactionList, Date date,
	                              List<StatisticsMerchantsOperateInfos> operateInfosList) {
		if (CollectionUtils.isEmpty(merchantsTransactionList)) return;

		Integer dateInt = getDateInt(date);
		//所有收入
		List<MerchantsTransactionVO> incomeList = merchantsTransactionList.stream().filter(e ->
				e.getTransactionActionType() ==
						MerchantsTransactionVO.TRANSACTION_ACTION_TYPE_IN).collect(Collectors.toList());
		if (CollectionUtils.isNotEmpty(incomeList)) {
			//所有车辆收入
			List<MerchantsTransactionVO> deviceIncomeList = incomeList.stream().filter(e ->
					e.getUseType() ==
							PublicConstants.USE_TYPE_DEVICE).collect(Collectors.toList());
			//所有电池收入
			List<MerchantsTransactionVO> batteryIncomeList = incomeList.stream().filter(e ->
					e.getUseType() ==
							PublicConstants.USE_TYPE_BATTERY).collect(Collectors.toList());

			if (CollectionUtils.isNotEmpty(deviceIncomeList)) {
				Map<Integer, List<MerchantsTransactionVO>> listMap = deviceIncomeList.stream().
						collect(Collectors.groupingBy(MerchantsTransactionVO::getTransactionItem));
				//租金收入
				List<MerchantsTransactionVO> rent = listMap.get(MerchantsTransaction.ITEM_INSTALMENT);
				transactionCollect(rent, dateInt, operateInfosList, "rentIncomeIds", String.class);
				//以租代购收入
				List<MerchantsTransactionVO> stages = listMap.get(MerchantsTransaction.ITEM_BUY_INSTALMENT);
				transactionCollect(stages, dateInt, operateInfosList, "fqFeeIncomeIds", String.class);
				//全款购收入
				List<MerchantsTransactionVO> sell = listMap.get(MerchantsTransaction.ITEM_SELL);
				transactionCollect(sell, dateInt, operateInfosList, "fullPaymentIncomeIds", String.class);
				//商户保障服务 merchantServicesIncome
				List<MerchantsTransactionVO> merchantServicesIncome = listMap.get(MerchantsTransaction.ITEM_INSURANCE);
				transactionCollect(merchantServicesIncome, dateInt, operateInfosList, "merchantServicesIncomeIds", String.class);
				//损耗 lossIncome
				List<MerchantsTransactionVO> lossIncome = listMap.get(MerchantsTransaction.ITEM_LOSS);
				transactionCollect(lossIncome, dateInt, operateInfosList, "lossIncomeIds", String.class);
				//押金 depositIncome
				List<MerchantsTransactionVO> depositIncome = listMap.get(MerchantsTransaction.ITEM_DEPOSIT);
				transactionCollect(depositIncome, dateInt, operateInfosList, "depositIncomeIds", String.class);
				//还车尾款 returnEndIncome
				List<MerchantsTransactionVO> returnEndIncome = listMap.get(MerchantsTransaction.ITEM_RETURN_END_MONEY);
				transactionCollect(returnEndIncome, dateInt, operateInfosList, "returnEndIncomeIds", String.class);
				//寻车费 findMoneyIncome
				List<MerchantsTransactionVO> findMoneyIncome = listMap.get(MerchantsTransaction.ITEM_FIND);
				transactionCollect(findMoneyIncome, dateInt, operateInfosList, "findMoneyIncomeIds", String.class);
				//充值 rechargeIncome
				List<MerchantsTransactionVO> rechargeIncome = listMap.get(MerchantsTransaction.ITEM_RECHARGE);
				transactionCollect(rechargeIncome, dateInt, operateInfosList, "rechargeIncomeIds", String.class);
				//用车逾期费 delayFeeIncome
				List<MerchantsTransactionVO> delayFeeIncome = listMap.get(MerchantsTransaction.ITEM_ARREARS);
				transactionCollect(delayFeeIncome, dateInt, operateInfosList, "delayFeeIncomeIds", String.class);

				//违章处罚金额 returnTrafficIncome
				List<MerchantsTransactionVO> returnTrafficIncome = listMap.get(MerchantsTransaction.ITEM_RETURN_TRAFFIC);
				transactionCollect(returnTrafficIncome, dateInt, operateInfosList, "returnTrafficIncomeIds", String.class);
				//处理违章服务 returnTrafficServiceIncome
				List<MerchantsTransactionVO> returnTrafficServiceIncome = listMap.get(MerchantsTransaction.ITEM_RETURN_TRAFFIC);
				transactionCollect(returnTrafficServiceIncome, dateInt, operateInfosList, "returnTrafficServiceIncomeIds", String.class);
			}
			if (CollectionUtils.isNotEmpty(batteryIncomeList)) {
				Map<Integer, List<MerchantsTransactionVO>> listMap = batteryIncomeList.stream()
						.collect(Collectors.groupingBy(MerchantsTransactionVO::getTransactionItem));
				//电池逾期费 batteryDelayFeeIncome
				List<MerchantsTransactionVO> batteryDelayFeeIncome = listMap.get(MerchantsTransaction.ITEM_ARREARS);
				transactionCollect(batteryDelayFeeIncome, dateInt, operateInfosList, "batteryDelayFeeIncomeIds", String.class);
				//电池租金收入 batteryRentIncome
				List<MerchantsTransactionVO> batteryRentIncome = listMap.get(MerchantsTransaction.ITEM_INSTALMENT);
				transactionCollect(batteryRentIncome, dateInt, operateInfosList, "batteryRentIncomeIds", String.class);
				//还电池尾款收入 returnBatteryEndIncome
				List<MerchantsTransactionVO> returnBatteryEndIncome = listMap.get(MerchantsTransaction.ITEM_RETURN_END_MONEY);
				transactionCollect(returnBatteryEndIncome, dateInt, operateInfosList, "returnBatteryEndIncomeIds", String.class);
			}
		}
		//所有支出 Expenditure
		List<MerchantsTransactionVO> expenditureList = merchantsTransactionList.stream().filter(e ->
				e.getTransactionActionType() ==
						MerchantsTransactionVO.TRANSACTION_ACTION_TYPE_OUT).collect(Collectors.toList());
		if (CollectionUtils.isNotEmpty(expenditureList)) {
			//所有车辆支出
			List<MerchantsTransactionVO> deviceExpenditureList = expenditureList.stream().filter(e ->
					e.getUseType() ==
							MerchantsTransactionVO.USE_TYPE_DEVICE).collect(Collectors.toList());
			if (CollectionUtils.isNotEmpty(deviceExpenditureList)) {
				Map<Integer, List<MerchantsTransactionVO>> listMap = deviceExpenditureList.stream()
						.collect(Collectors.groupingBy(MerchantsTransactionVO::getTransactionItem));
				//退押金支出 depositExpenditure
				List<MerchantsTransactionVO> depositExpenditure = listMap.get(MerchantsTransaction.ITEM_DEPOSIT);
				transactionCollect(depositExpenditure, dateInt, operateInfosList, "depositExpenditureIds", String.class);
				//用车分润支出 shareExpenditure
				List<MerchantsTransactionVO> shareExpenditure = listMap.get(MerchantsTransaction.ITEM_SHARE);
				transactionCollect(shareExpenditure, dateInt, operateInfosList, "shareExpenditureIds", String.class);
				//取车佣金支出 channelGetExpenditure
				List<MerchantsTransactionVO> channelGetExpenditure = listMap.get(MerchantsTransaction.ITEM_CHANNEL_GET);
				transactionCollect(channelGetExpenditure, dateInt, operateInfosList, "channelGetExpenditureIds", String.class);
				//电池佣金支出 batteryCommissionExpenditure
//				List<MerchantsTransactionVO> batteryCommissionExpenditure = listMap.get(MerchantsTransaction.ITEM_BATTERY_OUT);
//				transactionCollect(batteryCommissionExpenditure, dateInt, operateInfosList, "batteryCommissionExpenditureIds", String.class);
				//推荐有奖支出 recommendExpenditure
				List<MerchantsTransactionVO> recommendExpenditure = listMap.get(MerchantsTransaction.ITEM_RECOMMEND);
				transactionCollect(recommendExpenditure, dateInt, operateInfosList, "recommendExpenditureIds", String.class);
			}
			//所有电池支出
			List<MerchantsTransactionVO> batteryExpenditureList = expenditureList.stream().filter(e ->
					e.getUseType() ==
							MerchantsTransactionVO.USE_TYPE_BATTERY).collect(Collectors.toList());
			if (CollectionUtils.isNotEmpty(batteryExpenditureList)) {
				Map<Integer, List<MerchantsTransactionVO>> listMap = batteryExpenditureList.stream()
						.collect(Collectors.groupingBy(MerchantsTransactionVO::getTransactionItem));
				//电池分润支出 batteryShareExpenditure
				List<MerchantsTransactionVO> batteryShareExpenditure = listMap.get(MerchantsTransaction.ITEM_SHARE);
				transactionCollect(batteryShareExpenditure, dateInt, operateInfosList, "batteryShareExpenditureIds", String.class);
			}
		}
	}

	@Override
	public void handleCooperationPartners(List<CooperationPartner> partnerList, Date date,
	                                      List<StatisticsMerchantsOperateInfos> operateInfosList, String field) {
		if (CollectionUtils.isEmpty(partnerList)) return;
		Integer dateInt = getDateInt(date);
		Map<Long, List<CooperationPartner>> listMap = partnerList.stream().collect(Collectors.groupingBy(CooperationPartner::getSalesman));
		for (Map.Entry<Long, List<CooperationPartner>> entry : listMap.entrySet()) {
			Long salesmanId = entry.getKey();
			List<CooperationPartner> partners = entry.getValue();
			// 判断当前数据是否已经存在
			Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
					.filter(s -> salesmanId.equals(s.getSalesman()) && dateInt.equals(s.getEndDay()))
					.findFirst();
			StatisticsMerchantsOperateInfos infos = optional.orElseGet(StatisticsMerchantsOperateInfos::new);
			// 设置基本信息
			if (!optional.isPresent()) {
				CooperationPartner vo = partners.get(0);
				infos.setCreateTime(new Date());
				infos.setMerchantsId(vo.getMerchantsPk());
				infos.setSalesman(salesmanId);
				infos.setEndDay(dateInt);
				operateInfosList.add(infos);
			}
			try {
				Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
				String methodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
				Method method = clz.getDeclaredMethod(methodName, String.class);
				List<Long> cooperIds = partners.stream().map(CooperationPartner::getId).distinct().collect(Collectors.toList());
				String s = JSONArray.toJSONString(cooperIds);
				method.invoke(infos, s);
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
				log.error("collect transaction failed, infos:{}, error:{}", infos, e);
			}
		}
	}

	@Override
	public void batchSave(List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos) {
		if (CollectionUtils.isEmpty(statisticsMerchantsOperateInfos)) {
			return;
		}
		try {
			this.saveBatch(statisticsMerchantsOperateInfos);
		} catch (Exception e) {
			log.info("save statisticsMerchantsOperateInfos failed, e:", e);
		}
	}

	@Override
	public void collectTotalInfos(List<StatisticsMerchantsOperateInfos> operateInfosList) {
		try {
			if (CollectionUtils.isEmpty(operateInfosList)) {
				return;
			}
			// 按照商户进行分类
			Map<Long, List<StatisticsMerchantsOperateInfos>> merchantsMap = operateInfosList.stream()
					.collect(Collectors.groupingBy(StatisticsMerchantsOperateInfos::getMerchantsId));
			for (Map.Entry<Long, List<StatisticsMerchantsOperateInfos>> entry : merchantsMap.entrySet()) {
				Long merchantsId = entry.getKey();
				List<StatisticsMerchantsOperateInfos> merchantsInfoList = entry.getValue();
				// 按照日期分类
				Map<Integer, List<StatisticsMerchantsOperateInfos>> listMap = merchantsInfoList.stream()
						.collect(Collectors.groupingBy(StatisticsMerchantsOperateInfos::getEndDay));
				for (Map.Entry<Integer, List<StatisticsMerchantsOperateInfos>> dateEntry : listMap.entrySet()) {
					Integer dateInt = dateEntry.getKey();
					List<StatisticsMerchantsOperateInfos> operateInfos = dateEntry.getValue();
					// 找出各个业务员的数据
					List<StatisticsMerchantsOperateInfos> list = operateInfos.stream()
							.filter(info -> !info.getSalesman().equals(SALESMAN_TOTAL)).collect(Collectors.toList());
					if (CollectionUtils.isEmpty(list)) {
						continue;
					}
					Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
							.filter(info -> info.getSalesman().equals(SALESMAN_TOTAL)
									&& info.getEndDay().equals(dateInt)
									&& info.getMerchantsId().equals(merchantsId))
							.findFirst();
					StatisticsMerchantsOperateInfos total = null;
					if (!optional.isPresent()) {
						total = new StatisticsMerchantsOperateInfos();
						total.setSalesman(SALESMAN_TOTAL);
						total.setEndDay(dateInt);
						total.setCreateTime(new Date());
						total.setMerchantsId(merchantsId);
						operateInfosList.add(total);
					} else {
						total = optional.get();
					}
					for (StatisticsMerchantsOperateInfos infos : list) {
						for (String field : FIELDS) {
							Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
							String getMethodName = "get" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
							String setMethodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
							Method getMethod = clz.getDeclaredMethod(getMethodName);
							Method setMethod = clz.getDeclaredMethod(setMethodName, String.class);
							Object params = getMethod.invoke(infos);
							if (params == null || StringUtils.isBlank(params.toString())) {
								continue;
							}
							Object totalCollect = getMethod.invoke(total);
							if (totalCollect == null || StringUtils.isBlank(totalCollect.toString())) {
								setMethod.invoke(total, params.toString());
							} else {
								List<Long> ids = JSONArray.parseArray(params.toString(), Long.class);
								List<Long> collect = JSONArray.parseArray(totalCollect.toString(), Long.class);
								collect.addAll(ids);
								setMethod.invoke(total, JSONArray.toJSONString(collect));
							}
						}
					}
				}
			}
		} catch (Exception e) {
			log.error("collectTotalInfos: ", e);
		}
	}

	private void transactionCollect(List<MerchantsTransactionVO> transactionVOS, Integer dateInt,
	                                List<StatisticsMerchantsOperateInfos> operateInfosList, String field, Class<?> paramClz) {
		if (CollectionUtils.isEmpty(transactionVOS)) return;
		Map<Long, List<MerchantsTransactionVO>> listMap = transactionVOS.stream().collect(Collectors.groupingBy(MerchantsTransactionVO::getSalesman));
		for (Map.Entry<Long, List<MerchantsTransactionVO>> entry : listMap.entrySet()) {
			Long salesmanId = entry.getKey();
			List<MerchantsTransactionVO> transactionList = entry.getValue();
			// 判断当前数据是否已经存在
			Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
					.filter(s -> salesmanId.equals(s.getSalesman()) && dateInt.equals(s.getEndDay()))
					.findFirst();
			StatisticsMerchantsOperateInfos infos = optional.orElseGet(StatisticsMerchantsOperateInfos::new);
			// 设置基本信息
			if (!optional.isPresent()) {
				MerchantsTransactionVO vo = transactionList.get(0);
				infos.setCreateTime(new Date());
				infos.setMerchantsId(vo.getMerchantsId());
				infos.setSalesman(salesmanId);
				infos.setEndDay(dateInt);
				operateInfosList.add(infos);
			}
			try {
				Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
				String methodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
				Method method = clz.getDeclaredMethod(methodName, paramClz);
				List<Long> transactionPks = transactionList.stream().map(MerchantsTransactionVO::getTransactionPk).distinct().collect(Collectors.toList());
				String s = JSONArray.toJSONString(transactionPks);
				method.invoke(infos, s);
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
				log.error("collect transaction failed, infos:{}, error:{}", infos, e);
			}
		}
	}

	private void newDeviceCollect(List<Device> devices, Integer dateInt,
	                              List<StatisticsMerchantsOperateInfos> operateInfosList,
	                              String field, Class<?> paramClz) {
		if (CollectionUtils.isEmpty(devices)) return;
		Map<Long, List<Device>> listMap = devices.stream().collect(Collectors.groupingBy(Device::getHolderId));
		for (Map.Entry<Long, List<Device>> entry : listMap.entrySet()) {
			Long salesmanId = entry.getKey();
			List<Device> deviceList = entry.getValue();
			// 判断当前数据是否已经存在
			Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
					.filter(s -> salesmanId.equals(s.getSalesman()) && dateInt.equals(s.getEndDay()))
					.findFirst();
			StatisticsMerchantsOperateInfos infos = optional.orElseGet(StatisticsMerchantsOperateInfos::new);
			// 设置基本信息
			if (!optional.isPresent()) {
				Device vo = deviceList.get(0);
				infos.setCreateTime(new Date());
				infos.setMerchantsId(vo.getMerchantsPk());
				infos.setSalesman(salesmanId);
				infos.setEndDay(dateInt);
				operateInfosList.add(infos);
			}
			try {
				Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
				String methodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
				Method method = clz.getDeclaredMethod(methodName, paramClz);
				List<Long> devicePks = deviceList.stream().map(Device::getDevicePk).distinct().collect(Collectors.toList());
				String s = JSONArray.toJSONString(devicePks);
				method.invoke(infos, s);
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
				log.error("collect returns failed, infos:{}, error:{}", infos, e);
			}
		}
	}

	private void newReturnCollect(List<ReturnDeviceVO> returnDeviceVOS, Integer dateInt,
	                              List<StatisticsMerchantsOperateInfos> operateInfosList,
	                              String field, Class<?> paramClz) {
		if (CollectionUtils.isEmpty(returnDeviceVOS)) {
			return;
		}
		// 根据业务员区分
		Map<Long, List<ReturnDeviceVO>> listMap = returnDeviceVOS.stream().collect(Collectors.groupingBy(ReturnDeviceVO::getSalesman));
		for (Map.Entry<Long, List<ReturnDeviceVO>> entry : listMap.entrySet()) {
			Long salesmanId = entry.getKey();
			List<ReturnDeviceVO> returns = entry.getValue();
			// 判断当前数据是否已经存在
			Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
					.filter(s -> salesmanId.equals(s.getSalesman()) && dateInt.equals(s.getEndDay()))
					.findFirst();
			StatisticsMerchantsOperateInfos infos = optional.orElseGet(StatisticsMerchantsOperateInfos::new);
			// 设置基本信息
			if (!optional.isPresent()) {
				ReturnDeviceVO vo = returns.get(0);
				infos.setCreateTime(new Date());
				infos.setMerchantsId(vo.getMerchantsPk());
				infos.setSalesman(salesmanId);
				infos.setEndDay(dateInt);
				operateInfosList.add(infos);
			}
			try {
				Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
				String methodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
				Method method = clz.getDeclaredMethod(methodName, paramClz);
				List<Long> returnPks = returns.stream().map(ReturnDeviceVO::getReturnPk).distinct().collect(Collectors.toList());
				String s = JSONArray.toJSONString(returnPks);
				method.invoke(infos, s);
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
				log.error("collect returns failed, infos:{}, error:{}", infos, e);
			}
		}
	}

	private void newOrderCollect(List<UserOrderVo> orders, Integer dateInt,
	                             List<StatisticsMerchantsOperateInfos> operateInfosList, String field,
	                             Class<?> paramClz) {
		if (CollectionUtils.isEmpty(orders)) {
			return;
		}
		Map<Long, List<UserOrderVo>> listMap = orders.stream().collect(Collectors.groupingBy(UserOrderVo::getSalesman));
		for (Map.Entry<Long, List<UserOrderVo>> entry : listMap.entrySet()) {
			Long salesmanId = entry.getKey();
			List<UserOrderVo> orderVos = entry.getValue();
			if (CollectionUtils.isEmpty(orders)) {
				continue;
			}
			// 判断当前数据是否已经存在
			Optional<StatisticsMerchantsOperateInfos> optional = operateInfosList.stream()
					.filter(s -> salesmanId.equals(s.getSalesman()) && dateInt.equals(s.getEndDay()))
					.findFirst();
			StatisticsMerchantsOperateInfos infos = optional.orElseGet(StatisticsMerchantsOperateInfos::new);
			// 设置基本信息
			if (!optional.isPresent()) {
				UserOrderVo vo = orderVos.get(0);
				infos.setCreateTime(new Date());
				infos.setMerchantsId(vo.getMerchantsPk());
				infos.setSalesman(salesmanId);
				infos.setEndDay(dateInt);
				operateInfosList.add(infos);
			}
			try {
				Class<StatisticsMerchantsOperateInfos> clz = StatisticsMerchantsOperateInfos.class;
				String methodName = "set" + field.substring(0, 1).toUpperCase(Locale.ROOT) + field.substring(1);
				Method method = clz.getDeclaredMethod(methodName, paramClz);
				List<Long> orderPks = orderVos.stream().map(UserOrderVo::getOrderPk).distinct().collect(Collectors.toList());
				String s = JSONArray.toJSONString(orderPks);
				method.invoke(infos, s);
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
				log.error("collect orders failed, infos:{}, error:{}", infos, e);
			}
		}
	}

	private Integer getDateInt(Date date) {
		String format = DateUtils.format(date, DateUtils.DATE_YYYYMMDD);
		return NumberUtils.toInt(format);
	}

}
