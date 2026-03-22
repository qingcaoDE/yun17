package com.hw.system.service.statistics.impl;

import cn.hutool.core.date.DateTime;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.StatisticsMerchantsOperate;
import com.hw.common.core.enums.merchants.MerchantsTypeEnum;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.utils.date.DateUtil;
import com.hw.system.mapper.common.StatisticsMerchantsOperateMapper;
import com.hw.system.req.statistics.StatisticsMerchantsOperateListReq;
import com.hw.system.service.statistics.StatisticsMerchantsOperateService;
import com.hw.system.vo.statistics.StatisticsMerchantsOperateVO;
import com.hw.system.vo.statistics.TableDataMerchantsOperateInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @Description 商户运营统计service实现类
 * @PackageName com.hw.system.service.statistics.impl
 * @Classname StatisticsMerchantsOperateServiceImpl
 * @Author hewen
 * @Date 2023/8/16 10:26
 */
@Slf4j
@Service
public class StatisticsMerchantsOperateServiceImpl
		extends ServiceImpl<StatisticsMerchantsOperateMapper, StatisticsMerchantsOperate>
		implements StatisticsMerchantsOperateService {

	@Override
	public TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getGroupList(StatisticsMerchantsOperateListReq req) {
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> dataInfo = new TableDataMerchantsOperateInfo<>();
		if (req.getDimension() == null) {
			return dataInfo.error("查询维度必须存在");
		}
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> time = inspectionTime(req);
		if (time.fail()) {
			return time;
		}
		Page<StatisticsMerchantsOperateVO> page = QueryRequest.getPage(req);
		//获取需要分页数据的ids集合
		IPage<Long> iPageIds = this.baseMapper.getGroupList(req, page);
		dataInfo.setTotal(iPageIds.getTotal());
		//将需要查询的当前页的ids集合赋值
		req.setIds(iPageIds.getRecords());
		List<StatisticsMerchantsOperateVO> voList = this.baseMapper.getList(req);
		//统计数据
		StatisticsMerchantsOperateVO operate = new StatisticsMerchantsOperateVO();
		//数据分组临时数据
		Map<Long, List<StatisticsMerchantsOperateVO>> collectTemp;
		//数据分组
		Map<Long, List<StatisticsMerchantsOperateVO>> collect;
		voList = voList.stream().peek(e ->
				e.setMerchantsTypeName(MerchantsTypeEnum.getName(e.getMerchantsType()))
		).collect(Collectors.toList());
		//商户维度
		if (req.getDimension().equals(StatisticsMerchantsOperateListReq.DIMENSION_MERCHANTS)) {
			collectTemp = voList.stream().collect(Collectors.groupingBy(StatisticsMerchantsOperateVO::getMerchantsId));
		} else {
			collectTemp = voList.stream().collect(Collectors.groupingBy(StatisticsMerchantsOperateVO::getSalesman));
		}
		//不打乱排序
		collect = new LinkedHashMap<>();
		collectTemp.entrySet().stream().sorted(Map.Entry.<Long, List<StatisticsMerchantsOperateVO>>comparingByKey().reversed())
				.forEachOrdered(x -> collect.put(x.getKey(), x.getValue()));
		List<StatisticsMerchantsOperateVO> list = new LinkedList<>();
		//数据合并
		collect.forEach((id, vos) -> {
			StatisticsMerchantsOperateVO vo = new StatisticsMerchantsOperateVO();
			collectData(req, vo, vos);
			setFoundationValues(vo, vos);
			list.add(vo);
		});
		//统计数据
		if (list.size() > 0) {
			collectData(req, operate, list);
			dataInfo.setStatistics(operate);
		}
		dataInfo.setData(list);
		return dataInfo.success();
	}

	//赋值基础数据
	private void setFoundationValues(StatisticsMerchantsOperateVO vo, List<StatisticsMerchantsOperateVO> vos) {
		StatisticsMerchantsOperateVO operateVO = vos.get(0);
		vo.setId(0L);
		vo.setMerchantsType(operateVO.getMerchantsType());
		vo.setMerchantsTypeName(operateVO.getMerchantsTypeName());
		vo.setMerchantsId(operateVO.getMerchantsId());
		vo.setCreateTime(operateVO.getCreateTime());
		vo.setMerchantsName(operateVO.getMerchantsName());
		vo.setSalesman(operateVO.getSalesman());
		vo.setSalesmanName(operateVO.getSalesmanName());
	}

	@Override
	public TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getList(StatisticsMerchantsOperateListReq req) {
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> dataInfo = new TableDataMerchantsOperateInfo<>();
		if (req.getDimension() == null) {
			return dataInfo.error("查询维度必须存在");
		}
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> time = inspectionTime(req);
		if (time.fail()) {
			return time;
		}
		Page<StatisticsMerchantsOperateVO> page = QueryRequest.getPage(req);
		IPage<StatisticsMerchantsOperateVO> iPage = this.baseMapper.getList(req, page);
		iPage.setRecords(iPage.getRecords().stream().peek(e ->
				e.setMerchantsTypeName(MerchantsTypeEnum.getName(e.getMerchantsType()))
		).collect(Collectors.toList()));
		//统计数据
		StatisticsMerchantsOperateVO operate = new StatisticsMerchantsOperateVO();
		if (iPage.getRecords().size() > 0) {
			collectData(req, operate, iPage.getRecords());
			dataInfo.setStatistics(operate);
		}
		dataInfo.setDataPage(iPage);
		return dataInfo.success();
	}

	//时间检查
	private TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	inspectionTime(StatisticsMerchantsOperateListReq req) {
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> dataInfo = new TableDataMerchantsOperateInfo<>();
		if (StringUtils.isBlank(req.getStartTime()) || StringUtils.isBlank(req.getEndTime())) {
			return dataInfo.error("必须存在时间查询范围");
		}
		req.setStartTime(DateUtil.getStartTime(req.getStartTime()));
		req.setEndTime(DateUtil.getEndTime(req.getEndTime()));
		DateTime startDate = cn.hutool.core.date.DateUtil.parse(req.getStartTime());
		DateTime endDate = cn.hutool.core.date.DateUtil.parse(req.getEndTime());
		if (startDate.getTime() > endDate.getTime()) {
			return dataInfo.error("开始时间必须小于结束时间");
		}
		long month = cn.hutool.core.date.DateUtil.betweenMonth(cn.hutool.core.date.DateUtil.parse(req.getStartTime()),
				cn.hutool.core.date.DateUtil.parse(req.getEndTime()), true);
		if (month > 12) {
			return dataInfo.error("时间范围最大为1年");
		}
		return dataInfo.success();
	}

	//统计数据
	private void collectData(StatisticsMerchantsOperateListReq req,
	                         StatisticsMerchantsOperateVO operate,
	                         List<StatisticsMerchantsOperateVO> list) {
		long start = System.currentTimeMillis();
		if (CollectionUtils.isEmpty(list)) {
			return;
		}
		operate.setMerchantsName("累计");
		//统计非累计数据 也需要分情况合并数据还是不合并数据
		List<StatisticsMerchantsOperateVO> voList;
		//业务员维度情况下 直接合并所有记录
		if (req.getDimension().equals(StatisticsMerchantsOperateListReq.DIMENSION_SALESMAN)) {
			voList = list;
		}
		//在非业务员情况下 也就是商户维度 这个时候 需要统计的是最新一条数据
		//根据商户id分组 按照时间获取不同分组的最大值 合并
		else {
			if (req.getDimension().equals(StatisticsMerchantsOperateListReq.DIMENSION_MERCHANTS)) {
				voList = list.stream().filter(e -> e.getSalesman() == -1)
						.collect(
								Collectors.groupingBy(StatisticsMerchantsOperateVO::getMerchantsId,
										Collectors.maxBy(Comparator.comparing(StatisticsMerchantsOperateVO::getCreateTime))
								))
						.values()
						.stream()
						.flatMap(o -> o.map(Stream::of).orElseGet(Stream::empty))
						//排序的意义不大了
//				.sorted(Comparator.comparing(StatisticsMerchantsOperateVO::getCreateTime).reversed())
						.collect(Collectors.toList());
			} else {
				voList = list.stream()
						.collect(
								Collectors.groupingBy(StatisticsMerchantsOperateVO::getMerchantsId,
										Collectors.maxBy(Comparator.comparing(StatisticsMerchantsOperateVO::getCreateTime))
								))
						.values()
						.stream()
						.flatMap(o -> o.map(Stream::of).orElseGet(Stream::empty))
						//排序的意义不大了
//				.sorted(Comparator.comparing(StatisticsMerchantsOperateVO::getCreateTime).reversed())
						.collect(Collectors.toList());
			}
		}

		// ------车辆数据---------
		// 查询租赁数据
		// 新租数
		int rentNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getRentNew).sum();
		operate.setRentNew(rentNew);
		// 退租数
		int rentOut = list.stream().mapToInt(StatisticsMerchantsOperateVO::getRentOut).sum();
		operate.setRentOut(rentOut);
		// 在租数
		int rent = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getRent).sum();
		operate.setRent(rent);
		// 查询以租代购数据
		int stagesNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getStagesNew).sum();
		int stagesOut = list.stream().mapToInt(StatisticsMerchantsOperateVO::getStagesOut).sum();
		int stages = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getStages).sum();
		operate.setStagesNew(stagesNew);
		operate.setStagesOut(stagesOut);
		operate.setStages(stages);
		// 查询销售数
		int sellNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getSellNew).sum();
		int sell = list.stream().mapToInt(StatisticsMerchantsOperateVO::getSellNew).sum();
		operate.setSellNew(sellNew);
		operate.setSell(sell);
		// 丢失数
		int loseNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getLoseNew).sum();
		int lose = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getLose).sum();
		operate.setLoseNew(loseNew);
		operate.setLose(lose);
		// 报废
		int scrapNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getScrapNew).sum();
		int scrap = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getScrap).sum();
		operate.setScrapNew(scrapNew);
		operate.setScrap(scrap);
		// 闲置
		int free = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getFree).sum();
		operate.setFree(free);
		// 外调车辆数
		int allotNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getAllotNew).sum();
		int allot = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getAllot).sum();
		operate.setAllotNew(allotNew);
		operate.setAllot(allot);
		// 待盘点车辆数
		int checkNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getCheckNew).sum();
		int checkEnd = list.stream().mapToInt(StatisticsMerchantsOperateVO::getCheckEnd).sum();
		int checkAll = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getCheckAll).sum();
		operate.setCheckNew(checkNew);
		operate.setCheckEnd(checkEnd);
		operate.setCheckAll(checkAll);
		// 租赁车辆逾期
		int overdueRentNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueRentNew).sum();
		int overdueRentEnd = list.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueRentEnd).sum();
		int overdueRent = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueRent).sum();
		operate.setOverdueRentNew(overdueRentNew);
		operate.setOverdueRentEnd(overdueRentEnd);
		operate.setOverdueRent(overdueRent);
		// 以租代购车辆逾期
		int overdueStagesNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueStagesNew).sum();
		int overdueStagesEnd = list.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueStagesEnd).sum();
		int overdueStages = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getOverdueStages).sum();
		operate.setOverdueStagesNew(overdueStagesNew);
		operate.setOverdueStagesEnd(overdueStagesEnd);
		operate.setOverdueStages(overdueStages);
		// 用户欠费
		int arrearsNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getArrearsNew).sum();
		int arrearsEnd = list.stream().mapToInt(StatisticsMerchantsOperateVO::getArrearsEnd).sum();
		int arrears = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getArrears).sum();
		operate.setArrearsNew(arrearsNew);
		operate.setArrearsEnd(arrearsEnd);
		operate.setArrears(arrears);

		// ------电池数据---------
		// 查询租赁数据
		int batteryRentNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryRentNew).sum();
		int batteryRentOut = list.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryRentOut).sum();
		int batteryRent = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryRent).sum();
		operate.setBatteryRentNew(batteryRentNew);
		operate.setBatteryRentOut(batteryRentOut);
		operate.setBatteryRent(batteryRent);
		// 逾期数
		int batteryOverdueRentNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryOverdueRentNew).sum();
		int batteryOverdueRentEnd = list.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryOverdueRentEnd).sum();
		int batteryOverdueRent = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getBatteryOverdueRent).sum();
		operate.setBatteryOverdueRentNew(batteryOverdueRentNew);
		operate.setBatteryOverdueRentEnd(batteryOverdueRentEnd);
		operate.setBatteryOverdueRent(batteryOverdueRent);

		// ------资金---------
		// 收入
		BigDecimal rentIncome = new BigDecimal(0);
		BigDecimal fqFeeIncome = new BigDecimal(0);
		BigDecimal fullPaymentIncome = new BigDecimal(0);
		BigDecimal merchantServicesIncome = new BigDecimal(0);
		BigDecimal lossIncome = new BigDecimal(0);
		BigDecimal depositIncome = new BigDecimal(0);
		BigDecimal returnEndIncome = new BigDecimal(0);
		BigDecimal findMoneyIncome = new BigDecimal(0);
		BigDecimal rechargeIncome = new BigDecimal(0);
		BigDecimal delayFeeIncome = new BigDecimal(0);
		BigDecimal batteryDelayFeeIncome = new BigDecimal(0);
		BigDecimal returnTrafficIncome = new BigDecimal(0);
		BigDecimal returnTrafficServiceIncome = new BigDecimal(0);
		BigDecimal batteryRentIncome = new BigDecimal(0);
		BigDecimal returnBatteryEndIncome = new BigDecimal(0);
		BigDecimal partsIncome = new BigDecimal(0);
		BigDecimal partsEquipmentIncome = new BigDecimal(0);
		BigDecimal phoneCardDistributionIncome = new BigDecimal(0);
		BigDecimal userDefinedIncome = new BigDecimal(0);
		// 支出
		BigDecimal phoneCardGeneralizationExpenditure = new BigDecimal(0);
		BigDecimal partsExpenditure = new BigDecimal(0);
		BigDecimal partsEquipmentExpenditure = new BigDecimal(0);
		BigDecimal depositExpenditure = new BigDecimal(0);
		BigDecimal shareExpenditure = new BigDecimal(0);
		BigDecimal longRentExpenditure = new BigDecimal(0);
		BigDecimal serviceChargeExpenditure = new BigDecimal(0);
		BigDecimal channelGetExpenditure = new BigDecimal(0);
		BigDecimal batteryCommissionExpenditure = new BigDecimal(0);
		BigDecimal recommendExpenditure = new BigDecimal(0);
		BigDecimal batteryShareExpenditure = new BigDecimal(0);
		BigDecimal withdrawalExpenditure = new BigDecimal(0);
		BigDecimal settlementMoney = new BigDecimal(0);
		for (StatisticsMerchantsOperateVO s : list) {
			// 收入
			rentIncome = rentIncome.add(s.getRentIncome());
			fqFeeIncome = fqFeeIncome.add(s.getFqFeeIncome());
			fullPaymentIncome = fullPaymentIncome.add(s.getFullPaymentIncome());
			merchantServicesIncome = merchantServicesIncome.add(s.getMerchantServicesIncome());
			lossIncome = lossIncome.add(s.getLossIncome());
			depositIncome = depositIncome.add(s.getDepositIncome());
			returnEndIncome = returnEndIncome.add(s.getReturnEndIncome());
			findMoneyIncome = findMoneyIncome.add(s.getFindMoneyIncome());
			rechargeIncome = rechargeIncome.add(s.getRechargeIncome());
			delayFeeIncome = delayFeeIncome.add(s.getDelayFeeIncome());
			batteryDelayFeeIncome = batteryDelayFeeIncome.add(s.getBatteryDelayFeeIncome());
			returnTrafficIncome = returnTrafficIncome.add(s.getReturnTrafficIncome());
			returnTrafficServiceIncome = returnTrafficServiceIncome.add(s.getReturnTrafficServiceIncome());
			batteryRentIncome = batteryRentIncome.add(s.getBatteryRentIncome());
			returnBatteryEndIncome = returnBatteryEndIncome.add(s.getReturnBatteryEndIncome());
			partsIncome = returnBatteryEndIncome.add(s.getPartsIncome());
			partsEquipmentIncome = returnBatteryEndIncome.add(s.getPartsEquipmentIncome());
			phoneCardDistributionIncome = returnBatteryEndIncome.add(s.getPhoneCardDistributionIncome());
			userDefinedIncome = userDefinedIncome.add(s.getUserDefinedIncome());
			// 支出
			phoneCardGeneralizationExpenditure = depositExpenditure.add(s.getPhoneCardGeneralizationExpenditure());
			partsExpenditure = depositExpenditure.add(s.getPartsExpenditure());
			partsEquipmentExpenditure = depositExpenditure.add(s.getPartsEquipmentExpenditure());
			depositExpenditure = depositExpenditure.add(s.getDepositExpenditure());
			shareExpenditure = shareExpenditure.add(s.getShareExpenditure());
			longRentExpenditure = longRentExpenditure.add(s.getLongRentExpenditure());
			serviceChargeExpenditure = serviceChargeExpenditure.add(s.getServiceChargeExpenditure());
			channelGetExpenditure = channelGetExpenditure.add(s.getChannelGetExpenditure());
			batteryCommissionExpenditure = batteryCommissionExpenditure.add(s.getBatteryCommissionExpenditure());
			recommendExpenditure = recommendExpenditure.add(s.getRecommendExpenditure());
			batteryShareExpenditure = batteryShareExpenditure.add(s.getBatteryShareExpenditure());
			withdrawalExpenditure = withdrawalExpenditure.add(s.getWithdrawalExpenditure());
			// 结算金额
			settlementMoney = settlementMoney.add(s.getSettlementMoney());
		}
		operate.setRentIncome(rentIncome);
		operate.setFqFeeIncome(fqFeeIncome);
		operate.setFullPaymentIncome(fullPaymentIncome);
		operate.setMerchantServicesIncome(merchantServicesIncome);
		operate.setLossIncome(lossIncome);
		operate.setDepositIncome(depositIncome);
		operate.setReturnEndIncome(returnEndIncome);
		operate.setFindMoneyIncome(findMoneyIncome);
		operate.setRechargeIncome(rechargeIncome);
		operate.setDelayFeeIncome(delayFeeIncome);
		operate.setBatteryDelayFeeIncome(batteryDelayFeeIncome);
		operate.setReturnTrafficIncome(returnTrafficIncome);
		operate.setReturnTrafficServiceIncome(returnTrafficServiceIncome);
		operate.setBatteryRentIncome(batteryRentIncome);
		operate.setReturnBatteryEndIncome(returnBatteryEndIncome);
		operate.setPartsIncome(partsIncome);
		operate.setPartsEquipmentIncome(partsEquipmentIncome);
		operate.setPhoneCardDistributionIncome(phoneCardDistributionIncome);
		operate.setUserDefinedIncome(userDefinedIncome);

		operate.setPhoneCardGeneralizationExpenditure(phoneCardGeneralizationExpenditure);
		operate.setPartsExpenditure(partsExpenditure);
		operate.setPartsEquipmentExpenditure(partsEquipmentExpenditure);
		operate.setDepositExpenditure(depositExpenditure);
		operate.setShareExpenditure(shareExpenditure);
		operate.setLongRentExpenditure(longRentExpenditure);
		operate.setServiceChargeExpenditure(serviceChargeExpenditure);
		operate.setChannelGetExpenditure(channelGetExpenditure);
		operate.setBatteryCommissionExpenditure(batteryCommissionExpenditure);
		operate.setRecommendExpenditure(recommendExpenditure);
		operate.setBatteryShareExpenditure(batteryShareExpenditure);
		operate.setWithdrawalExpenditure(withdrawalExpenditure);
		operate.setSettlementMoney(settlementMoney);
		// ------合作伙伴---------
		int cooperationPartnerNew = list.stream().mapToInt(StatisticsMerchantsOperateVO::getCooperationPartnerNew).sum();
		int cooperationPartnerOut = list.stream().mapToInt(StatisticsMerchantsOperateVO::getCooperationPartnerOut).sum();
		int cooperationPartner = voList.stream().mapToInt(StatisticsMerchantsOperateVO::getCooperationPartner).sum();
		operate.setCooperationPartnerNew(cooperationPartnerNew);
		operate.setCooperationPartnerOut(cooperationPartnerOut);
		operate.setCooperationPartner(cooperationPartner);
		// ------执行力---------
		int workOrderIng = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderIng).sum();
		int workOrderTimeoutIng = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderTimeoutIng).sum();
		int workOrderFinish = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderFinish).sum();
		int workOrderFinishTimeout = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderFinishTimeout).sum();
		int workOrderEndNotFinish = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderEndNotFinish).sum();
		int workOrderAll = list.stream().mapToInt(StatisticsMerchantsOperateVO::getWorkOrderAll).sum();
		operate.setWorkOrderIng(workOrderIng);
		operate.setWorkOrderTimeoutIng(workOrderTimeoutIng);
		operate.setWorkOrderFinish(workOrderFinish);
		operate.setWorkOrderFinishTimeout(workOrderFinishTimeout);
		operate.setWorkOrderEndNotFinish(workOrderEndNotFinish);
		operate.setWorkOrderAll(workOrderAll);
		// 完成总数
		int finishOrder = workOrderFinish + workOrderFinishTimeout;
		String workOrderFinishRate = "";
		if (finishOrder == 0) {
			workOrderFinishRate = "0";
		} else {
			BigDecimal finishOrderDecimal = new BigDecimal(finishOrder);
			BigDecimal workOrderTotalDecimal = new BigDecimal(workOrderAll * 100);
			double v = finishOrderDecimal.divide(workOrderTotalDecimal, 2, RoundingMode.HALF_UP).doubleValue();
			workOrderFinishRate = v + "%";
		}
		operate.setWorkOrderFinishRate(workOrderFinishRate);
		long end = System.currentTimeMillis();
		log.info("处理数据耗时：{}", end - start);
	}

}
