package com.hw.system.task.summary;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.constants.entity.PublicConstants;
import com.hw.common.core.constants.workorder.WorkOrderSendRecordConstants;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.entity.common.PackageInfo;
import com.hw.common.core.entity.common.CooperationPartner;
import com.hw.common.core.entity.common.MerchantsDeviceInventoryRecord;
import com.hw.common.core.entity.common.MerchantsTransaction;
import com.hw.common.core.entity.common.UserOrder;
import com.hw.common.core.entity.common.StatisticsMerchantsOperate;
import com.hw.common.core.entity.common.StatisticsMerchantsOperateInfos;
import com.hw.common.core.req.order.ArrearsReq;
import com.hw.common.core.utils.verify.MoneyUtil;
import com.hw.common.core.vo.device.DeviceDeploymentVo;
import com.hw.common.core.vo.device.ReturnDeviceVO;
import com.hw.common.core.vo.merchants.MerchantsDeviceInventoryRecordVo;
import com.hw.common.core.vo.merchants.MerchantsTransactionVO;
import com.hw.common.core.vo.order.ArrearsVO;
import com.hw.common.core.vo.order.UserOrderOverdueHistoryVO;
import com.hw.common.core.vo.order.UserOrderOverdueVO;
import com.hw.common.core.vo.order.UserOrderVo;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.service.statistics.StatisticsMerchantsOperateInfosService;
import com.hw.system.service.statistics.StatisticsMerchantsOperateService;
import com.hw.system.vo.device.UserDeviceRecordVO;
import com.hw.system.vo.order.OrderCostVO;
import com.hw.system.vo.workorder.WorkOrderSendRecordVO;
import jakarta.validation.constraints.NotNull;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * @Description 商户运营统计任务
 * @PackageName com.hw.system.task
 * @Classname MerchantsOperateTask
 * @Author hewen
 * @Date 2023/8/8 17:21
 */
@Component
@Slf4j
public class MerchantsOperateTask {

	//统计表
	@Resource
	private StatisticsMerchantsOperateService statisticsMerchantsOperateService;

	@Resource
	private StatisticsMerchantsOperateInfosService statisticsMerchantsOperateInfosService;

	private final Long masterId = -1L;

	private final String SALESMAN = "salesman";

	private final String HOLDER_ID = "holderId";

	//数据初始化
//	@PostConstruct
	public void allCheck() {
//		long count = statisticsMerchantsOperateService.count();
//		if (count > 0) {
//			return;
//		}
//		LambdaQueryWrapper<UserOrder> wrapper = new LambdaQueryWrapper<>();
//		wrapper.select(UserOrder::getCreateTime);
//		wrapper.groupBy(UserOrder::getCreateTime);
//		wrapper.orderByAsc(UserOrder::getCreateTime);
//		List<UserOrder> orderList = userOrderService.list(wrapper);
//		// 同一天只显示一条记录
//		orderList = orderList.stream().collect(
//				Collectors.collectingAndThen(Collectors.toCollection(
//						() -> new TreeSet<>(
//								Comparator.comparing(o ->
//										DateUtil.parse(DateUtil.format(o.getCreateTime(), "yyyy-MM-dd HH:mm:ss"),
//												"yyyy-MM-dd")
//								)
//						)), ArrayList::new));
//		Date date = new Date();
//		for (int i = 0; i < orderList.size(); i++) {
//			if (DateUtil.isSameDay(orderList.get(i).getCreateTime(), date)) {
//				orderList.remove(i);
//			}
//		}
//		for (UserOrder userOrder : orderList) {
//			log.warn("统计日期:{}", DateUtil.formatDate(userOrder.getCreateTime()));
//			merchantsOperateTask(userOrder.getCreateTime());
//		}
//		merchantsOperateTask(DateUtil.parse("2024-02-22") );
//		merchantsOperateTask(DateUtil.parse("2024-02-23") );
	}

	//赋值到对应的map中的不同字段的数据值
	private void set(Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                 Map<Long, Map<Long, Long>> map, String fieldName) {
		if (map.isEmpty()) {
			return;
		}
		map.forEach((id, vList) -> {
					if (listMap.containsKey(id)) {
						setValue(listMap, fieldName, id, vList);
					} else {
						Map<Long, StatisticsMerchantsOperate> longListMap = new HashMap<>();
						listMap.put(id, longListMap);
						setValue(listMap, fieldName, id, vList);
					}
				}
		);

	}

	//赋值操作
	private void setValue(Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                      String fieldName,
	                      Long id,
	                      Map<Long, Long> vList) {
		Map<Long, StatisticsMerchantsOperate> longListMap = listMap.get(id);
		//商户数据
		try {
			if (longListMap.containsKey(masterId)) {
				StatisticsMerchantsOperate operate = longListMap.get(masterId);
				reflectionAssignment(fieldName, operate, vList);
			} else {
				StatisticsMerchantsOperate operate = new StatisticsMerchantsOperate();
				reflectionAssignment(fieldName, operate, vList);
				longListMap.put(masterId, operate);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		vList.forEach((aLong, ts) -> {
			try {
				//各人员数据
				if (!Objects.equals(aLong, masterId)) {
					if (longListMap.containsKey(aLong)) {
						StatisticsMerchantsOperate operate = longListMap.get(aLong);
						reflectionAssignment(fieldName, operate, ts);
					} else {
						StatisticsMerchantsOperate operate = new StatisticsMerchantsOperate();
						reflectionAssignment(fieldName, operate, ts);
						longListMap.put(aLong, operate);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	//商户数据
	private void reflectionAssignment(String fieldName,
	                                  StatisticsMerchantsOperate operate,
	                                  Map<Long, Long> vList)
			throws NoSuchFieldException, IllegalAccessException {
		Field field = operate.getClass().getDeclaredField(fieldName);
		field.setAccessible(true);
		//数量类型
		if (field.getType().isAssignableFrom(Integer.class)) {
			AtomicReference<Long> values = new AtomicReference<>(0L);
			vList.forEach((k, v) -> values.updateAndGet(v1 -> v1 + v));
			field.set(operate, Math.toIntExact(values.get()));
		}
		//统计数值
		else if (field.getType().isAssignableFrom(BigDecimal.class)) {
			AtomicReference<Long> values = new AtomicReference<>(0L);
			vList.forEach((k, v) -> values.updateAndGet(v1 -> v1 + v));
			field.set(operate, MoneyUtil.divide100(values.get()));
		}
	}

	//各人员数据
	private void reflectionAssignment(String fieldName,
	                                  StatisticsMerchantsOperate operate,
	                                  Long value)
			throws NoSuchFieldException, IllegalAccessException {
		Field field = operate.getClass().getDeclaredField(fieldName);
		field.setAccessible(true);
		//数量类型
		if (field.getType().isAssignableFrom(Integer.class)) {
			field.set(operate, Math.toIntExact(value));
		}
		//统计数值
		else if (field.getType().isAssignableFrom(BigDecimal.class)) {
			field.set(operate, MoneyUtil.divide100(value));
		}
	}

	//在业务员id为空时设置业务员id为-1
	private <T> List<T> setMasterId(List<T> list, String fieldName) {
		list = list.stream().peek(e -> {
			try {
				Field field = e.getClass().getDeclaredField(fieldName);
				field.setAccessible(true);
				if (ObjectUtil.isEmpty(field.get(e))) {
					field.set(e, -1L);
				}
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}).collect(Collectors.toList());
		return list;
	}

	//二级分组
//	Map<Long, Map<Long, List<UserOrderVo>>> rentNewMap = toDayDeviceOrderList.stream().filter(u ->
//					PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
//							|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
//			.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
//					Collectors.groupingBy(e -> e.getSalesman() == null ? -1 : e.getSalesman(),
//							Collectors.toList())
//			));

	//每天0点45分执行 在逾期统计完成之后进行
	@Scheduled(cron = "0 45 0 * * ?")
	@SchedulerLock(name = "merchantsOperateTask", lockAtLeastFor = "60s", lockAtMostFor = "120s")
	public void merchantsOperateTask() {
		merchantsOperateTask(DateUtil.yesterday());
	}

	public void merchantsOperateTask(Date date) {
		if (date == null) {
			date = DateUtil.yesterday();
		}
		List<Merchants> merchants = new ArrayList<>();
		//需要查询的商户id集合
		List<Long> merchantIds = merchants.stream().map(Merchants::getId).collect(Collectors.toList());
		Date startDate = DateUtil.beginOfDay(date);
		Date endDate = DateUtil.endOfDay(date);
		//对于统计信息的记录list
		List<StatisticsMerchantsOperateInfos> merchantsOperateInfos = new ArrayList<>();
		//复合数据集合体 key是商户id map中的map集合的key是业务员id
		Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap = new HashMap<>();
		//统计订单相关数据
		setOrder(date, startDate, endDate, merchantsOperateInfos, listMap);
		//车辆等状态 t_device的状态查询 holder_id关联业务员
		statisticsDevice(date, startDate, endDate, merchantsOperateInfos, listMap, merchantIds);
		//车辆调拨 t_device_deployment  holder_id关联业务员
		statisticsAllot(startDate, endDate, listMap, merchantIds);
		//车辆盘点 t_merchants_device_inventory_record holder_id关联业务员
		statisticsCheck(startDate, endDate, listMap, merchantIds);
		//逾期数据
		statisticsOverdue(startDate, endDate, listMap, merchantIds);
		//用户欠费
		statisticsArrears(startDate, endDate, listMap, merchantIds);
		//商户财务统计
		statisticsMerchantsTransaction(startDate, endDate, listMap, merchantsOperateInfos);
		//合作伙伴
		statisticsCooperationPartner(startDate, endDate, listMap, merchantsOperateInfos, merchantIds);
		//工单部分
		statisticsWorkOrder(date, listMap, merchantIds);
		//将listMap复合数据提取出单list集合中
		List<StatisticsMerchantsOperate> list = new LinkedList<>();
		listMap.forEach((merchantsId, operateMap) ->
				operateMap.forEach((salesman, operate) -> {
					operate.setMerchantsId(merchantsId);
					operate.setSalesman(salesman);
					operate.setCreateTime(startDate);
					operate.setEndDay(Integer.valueOf(DateUtil.format(startDate, "yyyyMMdd")));
					list.add(operate);
				}));
		//完成率 workOrderFinishRate
		setListWorkOrderFinishRate(list);
		//商户结算金额
		setListSettlementMoney(list);
		//统计数据的商户id集合
		List<Long> listMerchantIds = list.stream()
				.map(StatisticsMerchantsOperate::getMerchantsId).distinct().collect(Collectors.toList());
		//取得差集 加入list集合 插入数据库
		List<Long> differenceMerchantIds = merchantIds.stream()
				.filter(element -> !listMerchantIds.contains(element))
				.collect(Collectors.toList());
		//本质意义都是为0或者空的数据 并无意义 只是老板为了方便 对性能影响不小
		for (Long aLong : differenceMerchantIds) {
			StatisticsMerchantsOperate operate = new StatisticsMerchantsOperate();
			operate.setMerchantsId(aLong);
			operate.setSalesman(-1L);
			operate.setCreateTime(startDate);
			operate.setEndDay(Integer.valueOf(DateUtil.format(startDate, "yyyyMMdd")));
			operate.setWorkOrderFinishRate("0%");
			list.add(operate);
		}
		// 详细信息汇总
		statisticsMerchantsOperateInfosService.collectTotalInfos(merchantsOperateInfos);
		statisticsMerchantsOperateService.saveBatch(list);
		statisticsMerchantsOperateInfosService.batchSave(merchantsOperateInfos);
	}

	//统计订单相关数据
	private void setOrder(Date date, Date startDate, Date endDate, List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos, Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap) {
		//查询当天的所有成功订单  其中数据包含了业务员id
		List<UserOrderVo> orderList = new ArrayList<>();
		orderList = setMasterId(orderList, SALESMAN);
		statisticsMerchantsOperateInfosService.handleNewUserOrder(orderList, date, statisticsMerchantsOperateInfos);
		//查询所有成功订单 不存在归还记录的  其中数据包含了业务员id
		List<UserOrderVo> allOrderList = new ArrayList<>();
		allOrderList = setMasterId(allOrderList, SALESMAN);
		//查询车辆使用记录 使用中数据 其中数据包含了业务员id
		List<UserDeviceRecordVO> deviceRecordList = new ArrayList<>();
		deviceRecordList = setMasterId(deviceRecordList, SALESMAN);
		//当日车辆订单
		List<UserOrderVo> toDayDeviceOrderList = orderList.stream().filter(e ->
				PublicConstants.USE_TYPE_DEVICE == e.getOrderSubType()).collect(Collectors.toList());
		//当日电池订单
		List<UserOrderVo> toDayBatteryOrderList = orderList.stream().filter(e ->
				PublicConstants.USE_TYPE_BATTERY == e.getOrderSubType()).collect(Collectors.toList());
		//所有车辆订单
		List<UserOrderVo> allDeviceOrderList = allOrderList.stream().filter(e ->
				PublicConstants.USE_TYPE_DEVICE == e.getOrderSubType()).collect(Collectors.toList());
		//所有电池订单
		List<UserOrderVo> allBatteryOrderList = allOrderList.stream().filter(e ->
				PublicConstants.USE_TYPE_BATTERY == e.getOrderSubType()).collect(Collectors.toList());
		//归还列表  其中数据包含了业务员id
		List<ReturnDeviceVO> returnList = new ArrayList<>();
		returnList = setMasterId(returnList, SALESMAN);
		statisticsMerchantsOperateInfosService.handleReturn(returnList, date, statisticsMerchantsOperateInfos);
		//车辆归还列表
		List<ReturnDeviceVO> returnDeviceList = returnList.stream().filter(e ->
				e.getUseType() == PublicConstants.USE_TYPE_DEVICE).collect(Collectors.toList());
		//电池归还列表
		List<ReturnDeviceVO> returnBatteryList = returnList.stream().filter(e ->
				e.getUseType() == PublicConstants.USE_TYPE_BATTERY).collect(Collectors.toList());
		//租贷和以租代购
		//新租车辆
		Map<Long, Map<Long, Long>> rentNewMap = getUserOrderRentMap(toDayDeviceOrderList);
		set(listMap, rentNewMap, "rentNew");
		//退租车辆
		Map<Long, Map<Long, Long>> rentOutMap = returnDeviceList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
								|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
				.collect(Collectors.groupingBy(ReturnDeviceVO::getMerchantsPk,
						Collectors.toMap(ReturnDeviceVO::getSalesman, e -> 1L, Long::sum)));
		set(listMap, rentOutMap, "rentOut");
		// 在租车辆数
		Map<Long, Map<Long, Long>> rentMap =
				deviceRecordList.stream().filter(u ->
								PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
										|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
						.collect(Collectors.groupingBy(UserDeviceRecordVO::getMerchantsPk,
								Collectors.toMap(UserDeviceRecordVO::getSalesman, e -> 1L, Long::sum)));
		set(listMap, rentMap, "rent");
		// 新增已租代购
		Map<Long, Map<Long, Long>> stagesNewMap = toDayDeviceOrderList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
				.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
						Collectors.toMap(UserOrderVo::getSalesman, e -> 1L, Long::sum)
				));
		set(listMap, stagesNewMap, "stagesNew");
		//已租代购退租
		Map<Long, Map<Long, Long>> stagesOutMap = returnDeviceList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
				.collect(Collectors.groupingBy(ReturnDeviceVO::getMerchantsPk,
						Collectors.toMap(ReturnDeviceVO::getSalesman, e -> 1L, Long::sum)
				));
		set(listMap, stagesOutMap, "stagesOut");
		//在以租代购总数
		Map<Long, Map<Long, Long>> stagesMap =
				deviceRecordList.stream().filter(u ->
								PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
						.collect(Collectors.groupingBy(UserDeviceRecordVO::getMerchantsPk,
								Collectors.toMap(UserDeviceRecordVO::getSalesman, e -> 1L, Long::sum)));
		set(listMap, stagesMap, "stages");
		//销售数 t_user_order
		// 出售车辆
		Map<Long, Map<Long, Long>> sellNewMap = toDayDeviceOrderList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_BUY == u.getPackageType())
				.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
						Collectors.toMap(UserOrderVo::getSalesman,
								e -> 1L, Long::sum)
				));
		set(listMap, sellNewMap, "sellNew");
		//总出售数
		Map<Long, Map<Long, Long>> sellMap = allDeviceOrderList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_BUY == u.getPackageType())
				.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
						Collectors.toMap(UserOrderVo::getSalesman,
								e -> 1L, Long::sum)
				));
		set(listMap, sellMap, "sell");
		//电池租贷和以租代购
		//电池新租数 batteryRentNew
		Map<Long, Map<Long, Long>> batteryRentNewMap =
				toDayBatteryOrderList.stream()
						.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
								Collectors.toMap(UserOrderVo::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryRentNewMap, "batteryRentNew");
		//电池退租数 batteryRentOut
		Map<Long, Map<Long, Long>> batteryRentOutMap =
				returnBatteryList.stream()
						.collect(Collectors.groupingBy(ReturnDeviceVO::getMerchantsPk,
								Collectors.toMap(ReturnDeviceVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryRentOutMap, "batteryRentOut");
		//电池在租数 batteryRent
		Map<Long, Map<Long, Long>> batteryRentMap =
				allBatteryOrderList.stream()
						.collect(Collectors.groupingBy(UserOrderVo::getMerchantsPk,
								Collectors.toMap(UserOrderVo::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryRentMap, "batteryRent");
	}

	//统计车辆
	private void statisticsDevice(Date date, Date startDate, Date endDate,
	                              List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos,
	                              Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                              List<Long> merchantIds) {
		//在线车辆数
		List<Device> deviceList = new ArrayList<>();
		deviceList = deviceList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsPk()))
				.collect(Collectors.toList());
		deviceList = setMasterId(deviceList, HOLDER_ID);
		//当天在线车辆数
		List<Device> todayDeviceList = deviceList.stream()
				.filter(e -> timeIsIn(e.getUpdateTime(), startDate, endDate)
				).collect(Collectors.toList());
		statisticsMerchantsOperateInfosService.handleDevice(todayDeviceList, date, statisticsMerchantsOperateInfos);
		//新增丢失数
		Map<Long, Map<Long, Long>> loseNewMap = todayDeviceList.stream()
				.filter(e -> e.getStatus() == Device.STATUS_LOST)
				.collect(Collectors.groupingBy(Device::getMerchantsPk,
						Collectors.toMap(Device::getHolderId,
								e -> 1L, Long::sum)
				));
		set(listMap, loseNewMap, "loseNew");
		//总丢失数
		Map<Long, Map<Long, Long>> loseMap = deviceList.stream()
				.filter(e -> e.getStatus() == Device.STATUS_LOST)
				.collect(Collectors.groupingBy(Device::getMerchantsPk,
						Collectors.toMap(Device::getHolderId,
								e -> 1L, Long::sum)
				));
		set(listMap, loseMap, "lose");
		//新增报废车辆数
		Map<Long, Map<Long, Long>> scrapNewMap = todayDeviceList.stream()
				.filter(e -> e.getStatus() == Device.STATUS_SCRAP)
				.collect(Collectors.groupingBy(Device::getMerchantsPk,
						Collectors.toMap(Device::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, scrapNewMap, "scrapNew");

		//总报废车辆数
		Map<Long, Map<Long, Long>> scrapMap = deviceList.stream()
				.filter(e -> e.getStatus() == Device.STATUS_SCRAP)
				.collect(Collectors.groupingBy(Device::getMerchantsPk,
						Collectors.toMap(Device::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, scrapMap, "scrap");
		//闲置数
		//空闲车辆数
		Map<Long, Map<Long, Long>> freeMap = deviceList.stream().filter(device ->
						//过滤条件,使用状态不为空且为未使用状态
						Optional.ofNullable(device.getUseStatus()).isPresent() &&
								Device.DEVICE_UN_USE == device.getUseStatus() &&
								Device.STATUS_OK == device.getStatus())
				.collect(Collectors.groupingBy(Device::getMerchantsPk,
						Collectors.toMap(Device::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, freeMap, "free");
	}

	//统计车辆调拨
	private void statisticsAllot(Date startDate, Date endDate,
	                             Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                             List<Long> merchantIds) {
		List<DeviceDeploymentVo> allDeviceDeploymentList
				= new ArrayList<>();
		allDeviceDeploymentList = allDeviceDeploymentList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getOldMerchantsId()))
				.collect(Collectors.toList());
		allDeviceDeploymentList = setMasterId(allDeviceDeploymentList, HOLDER_ID);
		//当天外调车辆数
		Map<Long, Map<Long, Long>> allotNewMap
				= allDeviceDeploymentList.stream()
				.filter(e -> e.getAuditTime().getTime() >= startDate.getTime())
				.collect(Collectors.groupingBy(DeviceDeploymentVo::getOldMerchantsId,
						Collectors.toMap(DeviceDeploymentVo::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, allotNewMap, "allotNew");

		//总外调车辆数
		Map<Long, Map<Long, Long>> allotMap
				= allDeviceDeploymentList.stream()
				.collect(Collectors.groupingBy(DeviceDeploymentVo::getOldMerchantsId,
						Collectors.toMap(DeviceDeploymentVo::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, allotMap, "allot");
	}

	//统计车辆盘点
	private void statisticsCheck(Date startDate, Date endDate,
	                             Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                             List<Long> merchantIds) {
		List<MerchantsDeviceInventoryRecordVo> merchantsDeviceInventoryRecordList =
				new ArrayList<>();
		merchantsDeviceInventoryRecordList = merchantsDeviceInventoryRecordList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsPk()))
				.collect(Collectors.toList());
		merchantsDeviceInventoryRecordList = setMasterId(merchantsDeviceInventoryRecordList, HOLDER_ID);
		//新增待盘点数
		Map<Long, Map<Long, Long>> checkNewMap
				= merchantsDeviceInventoryRecordList.stream()
				.filter(e -> e.getCreateTime().getTime() >= startDate.getTime() &&
						ObjectUtil.contains(
								Arrays.asList(
										MerchantsDeviceInventoryRecord.INVENTORY_STATUS_WAIT,
										MerchantsDeviceInventoryRecord.INVENTORY_STATUS_RENEW_WAIT),
								e.getInventoryStatus()))
				.collect(Collectors.groupingBy(MerchantsDeviceInventoryRecordVo::getMerchantsPk,
						Collectors.toMap(MerchantsDeviceInventoryRecordVo::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, checkNewMap, "checkNew");
		//已盘点数
		Map<Long, Map<Long, Long>> checkEndMap
				= merchantsDeviceInventoryRecordList.stream()
				.filter(e -> e.getCreateTime().getTime() >= startDate.getTime() &&
						e.getAuditTime() != null)
				.collect(Collectors.groupingBy(MerchantsDeviceInventoryRecordVo::getMerchantsPk,
						Collectors.toMap(MerchantsDeviceInventoryRecordVo::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, checkEndMap, "checkEnd");
		//总待盘点数
		Map<Long, Map<Long, Long>> checkAllMap
				= merchantsDeviceInventoryRecordList.stream()
				.filter(e -> ObjectUtil.contains(
						Arrays.asList(
								MerchantsDeviceInventoryRecord.INVENTORY_STATUS_WAIT,
								MerchantsDeviceInventoryRecord.INVENTORY_STATUS_RENEW_WAIT),
						e.getInventoryStatus()))
				.collect(Collectors.groupingBy(MerchantsDeviceInventoryRecordVo::getMerchantsPk,
						Collectors.toMap(MerchantsDeviceInventoryRecordVo::getHolderId, e -> 1L, Long::sum)
				));
		set(listMap, checkAllMap, "checkAll");
	}

	//统计逾期
	private void statisticsOverdue(Date startDate, Date endDate,
	                               Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                               List<Long> merchantIds) {
		List<UserOrderOverdueVO> overdueList = new ArrayList<>();
		overdueList = overdueList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsPk()))
				.collect(Collectors.toList());
		overdueList = setMasterId(overdueList, SALESMAN);
		//逾期历史数据 可以理解为逾期处理的时间
		List<UserOrderOverdueHistoryVO> overdueHistoryList =
				new ArrayList<>();
		overdueHistoryList = setMasterId(overdueHistoryList, SALESMAN);
		//当日逾期数据
		List<UserOrderOverdueVO> toDayOverdueList
				= overdueList.stream().filter(e -> e.getCreateTime().getTime() >= startDate.getTime())
				.collect(Collectors.toList());

		//新增租车逾期数
		Map<Long, Map<Long, Long>> overdueRentNewMap =
				toDayOverdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u ->
								PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
										|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueRentNewMap, "overdueRentNew");
		//处理租车逾期数
		Map<Long, Map<Long, Long>> overdueRentEndMap =
				overdueHistoryList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u ->
								PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
										|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueHistoryVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueHistoryVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueRentEndMap, "overdueRentEnd");
		//现有租车逾期数
		Map<Long, Map<Long, Long>> overdueRentMap =
				overdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u ->
								PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
										|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueRentMap, "overdueRent");
		//新增以租代购车逾期数 overdueStagesNew
		Map<Long, Map<Long, Long>> overdueStagesNewMap =
				toDayOverdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u -> PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueStagesNewMap, "overdueStagesNew");
		//处理以租代购车逾期数 overdueStagesEnd
		Map<Long, Map<Long, Long>> overdueStagesEndMap =
				overdueHistoryList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u -> PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueHistoryVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueHistoryVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueStagesEndMap, "overdueStagesEnd");
		//现有以租代购车逾期数 overdueStages
		Map<Long, Map<Long, Long>> overdueStagesMap =
				overdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_DEVICE)
						.filter(u -> PackageInfo.PACKAGE_TYPE_BY_STAGES == u.getPackageType())
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, overdueStagesMap, "overdueStages");
		//新增电池逾期数 batteryOverdueRentNew
		Map<Long, Map<Long, Long>> batteryOverdueRentNewMap =
				toDayOverdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_BATTERY)
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryOverdueRentNewMap, "batteryOverdueRentNew");
		//处理电池逾期数 batteryOverdueRentEnd
		Map<Long, Map<Long, Long>> batteryOverdueRentEndMap =
				overdueHistoryList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_BATTERY)
						.collect(Collectors.groupingBy(UserOrderOverdueHistoryVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueHistoryVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryOverdueRentEndMap, "batteryOverdueRentEnd");
		//现有电池逾期数 batteryOverdueRent
		Map<Long, Map<Long, Long>> batteryOverdueRentMap =
				overdueList.stream()
						.filter(e -> e.getUseType() == PublicConstants.USE_TYPE_BATTERY)
						.collect(Collectors.groupingBy(UserOrderOverdueVO::getMerchantsPk,
								Collectors.toMap(UserOrderOverdueVO::getSalesman, e -> 1L, Long::sum)
						));
		set(listMap, batteryOverdueRentMap, "batteryOverdueRent");
	}

	//统计用户欠费
	private void statisticsArrears(Date startDate, Date endDate,
	                               Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                               List<Long> merchantIds) {
		ArrearsReq arrearsReq = new ArrearsReq();
		arrearsReq.setUseType(PublicConstants.USE_TYPE_DEVICE);
		IPage<ArrearsVO> arrearsPage = new Page<>();
		//欠费记录
		List<ArrearsVO> arrearsList = arrearsPage.getRecords();
		arrearsList = arrearsList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsPk()))
				.collect(Collectors.toList());
		//对用户id去重
//		arrearsList = arrearsList.stream().collect(Collectors.collectingAndThen(
//				Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ArrearsVO::getUserPk).reversed())),
//				ArrayList::new));
		arrearsList = setMasterId(arrearsList, "salesmanId");
		//新增欠费用户数 arrearsNew
		Map<Long, Map<Long, Long>> arrearsNewMap = arrearsList.stream()
				.filter(e -> timeIsIn(e.getCreateTime(), startDate, endDate))
				.collect(Collectors.groupingBy(ArrearsVO::getMerchantsPk,
						Collectors.toMap(ArrearsVO::getSalesmanId, e -> 1L, Long::sum)
				));
		set(listMap, arrearsNewMap, "arrearsNew");
		//处理欠费用户数 arrearsEnd
		List<OrderCostVO> costList = new ArrayList<>();
		costList = setMasterId(costList, SALESMAN);
		Map<Long, Map<Long, Long>> arrearsEndMap = costList.stream()
				.collect(Collectors.groupingBy(OrderCostVO::getMerchantsPk,
						Collectors.toMap(OrderCostVO::getSalesman, e -> 1L, Long::sum)));
		set(listMap, arrearsEndMap, "arrearsEnd");
		//现有欠费用户数 arrears
		Map<Long, Map<Long, Long>> arrearsMap = arrearsList.stream()
				.filter(e -> e.getCreateTime().getTime() <= endDate.getTime())
				.collect(Collectors.groupingBy(ArrearsVO::getMerchantsPk,
						Collectors.toMap(ArrearsVO::getSalesmanId, e -> 1L, Long::sum)
				));
		set(listMap, arrearsMap, "arrears");
	}

	//统计工单部分
	private void statisticsWorkOrder(Date date,
	                                 Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                                 List<Long> merchantIds) {
		TableDataInfo<WorkOrderSendRecordVO> sendRecordTableDataInfo =
				new TableDataInfo<>();
		//总工单数
		List<WorkOrderSendRecordVO> sendRecordList = sendRecordTableDataInfo.getData();
		sendRecordList = sendRecordList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsId()))
				.collect(Collectors.toList());
		//未超时进行中 workOrderIng
		Map<Long, Map<Long, Long>> workOrderIngMap =
				statisticsWorkOrderSend(sendRecordList, WorkOrderSendRecordConstants.WORK_ORDER_STATUS_ON);
		set(listMap, workOrderIngMap, "workOrderIng");
		//延期进行中 workOrderTimeoutIng
		Map<Long, Map<Long, Long>> workOrderTimeoutIngMap =
				statisticsWorkOrderSend(sendRecordList, WorkOrderSendRecordConstants.WORK_ORDER_STATUS_ON_OVERTIME);
		set(listMap, workOrderTimeoutIngMap, "workOrderTimeoutIng");
		//正常完成 workOrderFinish
		Map<Long, Map<Long, Long>> workOrderFinishMap =
				statisticsWorkOrderSend(sendRecordList, WorkOrderSendRecordConstants.WORK_ORDER_STATUS_SUCCESS_IN_TIME);
		set(listMap, workOrderFinishMap, "workOrderFinish");
		//超时完成 workOrderFinishTimeout
		Map<Long, Map<Long, Long>> workOrderFinishTimeoutMap =
				statisticsWorkOrderSend(sendRecordList, WorkOrderSendRecordConstants.WORK_ORDER_STATUS_SUCCESS_OVERTIME);
		set(listMap, workOrderFinishTimeoutMap, "workOrderFinishTimeout");
		//结束，未完成 workOrderEndNotFinish
		Map<Long, Map<Long, Long>> workOrderEndNotFinishMap =
				statisticsWorkOrderSend(sendRecordList, WorkOrderSendRecordConstants.WORK_ORDER_STATUS_END_FAIL);
		set(listMap, workOrderEndNotFinishMap, "workOrderEndNotFinish");
		//所有工单数 workOrderAll
		Map<Long, Map<Long, Long>> workOrderAllMap = sendRecordList.stream()
				.collect(Collectors.groupingBy(WorkOrderSendRecordVO::getMerchantsId,
						Collectors.toMap(WorkOrderSendRecordVO::getReceiveUserId, e -> 1L, Long::sum)
				));
		set(listMap, workOrderAllMap, "workOrderAll");
	}

	//工单统计
	@NotNull
	private Map<Long, Map<Long, Long>> statisticsWorkOrderSend(List<WorkOrderSendRecordVO> list,
	                                                           Integer workOrderStatus) {
		return list.stream()
				.filter(e -> e.getWorkOrderStatus().equals(workOrderStatus))
				.collect(Collectors.groupingBy(WorkOrderSendRecordVO::getMerchantsId,
						Collectors.toMap(WorkOrderSendRecordVO::getReceiveUserId,
								e -> 1L, Long::sum)
				));
	}

	//统计合作伙伴
	private void statisticsCooperationPartner(Date startDate, Date endDate, Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                                          List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos,
	                                          List<Long> merchantIds) {
		// 新增
		LambdaQueryWrapper<CooperationPartner> wrapperNew = new LambdaQueryWrapper<>();
		wrapperNew.ge(CooperationPartner::getBindingTime, startDate);
		wrapperNew.le(CooperationPartner::getBindingTime, endDate);
		wrapperNew.eq(CooperationPartner::getCooperationStatus, CooperationPartner.COOPERATION_STATUS_BINDING);
		List<CooperationPartner> partnerList = new ArrayList<>();
		partnerList = partnerList.stream()
				//排除掉不需要的商户
				.filter(e -> merchantIds.contains(e.getMerchantsPk()))
				.collect(Collectors.toList());
		if (CollectionUtils.isNotEmpty(partnerList)) {
			partnerList = setMasterId(partnerList, SALESMAN);
			Map<Long, Map<Long, Long>> longMapMap = partnerList.stream().collect(Collectors.groupingBy(CooperationPartner::getMerchantsPk,
					Collectors.toMap(CooperationPartner::getSalesman, e -> 1L, Long::sum)
			));
			set(listMap, longMapMap, "cooperationPartnerNew");
			statisticsMerchantsOperateInfosService.handleCooperationPartners(partnerList, startDate, statisticsMerchantsOperateInfos, "cooperationPartnerNewIds");
		}
		// 失效
		LambdaQueryWrapper<CooperationPartner> wrapperOut = new LambdaQueryWrapper<>();
		wrapperOut.ge(CooperationPartner::getUnbindingTime, startDate);
		wrapperOut.le(CooperationPartner::getUnbindingTime, endDate);
		wrapperOut.eq(CooperationPartner::getCooperationStatus, CooperationPartner.COOPERATION_STATUS_UNBINDING);
		List<CooperationPartner> partnerOutList = new ArrayList<>();
		if (CollectionUtils.isNotEmpty(partnerOutList)) {
			partnerOutList = setMasterId(partnerOutList, SALESMAN);
			Map<Long, Map<Long, Long>> longMapMap = partnerOutList.stream().collect(Collectors.groupingBy(CooperationPartner::getMerchantsPk,
					Collectors.toMap(CooperationPartner::getSalesman, e -> 1L, Long::sum)
			));
			set(listMap, longMapMap, "cooperationPartnerOut");
			statisticsMerchantsOperateInfosService.handleCooperationPartners(partnerList, startDate, statisticsMerchantsOperateInfos, "cooperationPartnerOutIds");
		}
	}

	@NotNull
	private Map<Long, Map<Long, Long>> getUserOrderRentMap(List<UserOrderVo> toDayDeviceOrderList) {
		return toDayDeviceOrderList.stream().filter(u ->
						PackageInfo.PACKAGE_TYPE_LONG_RENT == u.getPackageType()
								|| PackageInfo.PACKAGE_TYPE_SMALL_RENT == u.getPackageType())
				.collect(Collectors.groupingBy(UserOrder::getMerchantsPk,
						Collectors.toMap(UserOrderVo::getSalesman,
								e -> 1L, Long::sum)
				));
	}

	//商户财务统计
	private void statisticsMerchantsTransaction(Date startDate,
	                                            Date endDate,
	                                            Map<Long, Map<Long, StatisticsMerchantsOperate>> listMap,
	                                            List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos) {
		Date parsed = DateUtil.parse("2023-6-19 00:00:00");
		//6月19前的数据
		boolean ago = parsed.getTime() <= startDate.getTime();
		//查询到所有当日成功交易
		List<MerchantsTransactionVO> merchantsTransactionList = new ArrayList<>();
		merchantsTransactionList = setMasterId(merchantsTransactionList, SALESMAN);
		statisticsMerchantsOperateInfosService.handleTransaction(merchantsTransactionList, startDate, statisticsMerchantsOperateInfos);
		//所有收入 income
		List<MerchantsTransactionVO> incomeList = getByTransactionActionType(merchantsTransactionList, MerchantsTransactionVO.TRANSACTION_ACTION_TYPE_IN);
		//所有车辆收入
		List<MerchantsTransactionVO> deviceIncomeList = getByUseType(incomeList, PublicConstants.USE_TYPE_DEVICE);
		//所有电池收入
		List<MerchantsTransactionVO> batteryIncomeList = getByUseType(incomeList, PublicConstants.USE_TYPE_BATTERY);
		//所有电话卡收入
		List<MerchantsTransactionVO> phoneCardIncomeList = getByUseType(incomeList, PublicConstants.USE_TYPE_PHONE_CARD);
		//所有支出 Expenditure
		List<MerchantsTransactionVO> expenditureList = getByTransactionActionType(merchantsTransactionList, MerchantsTransactionVO.TRANSACTION_ACTION_TYPE_OUT);
		//所有车辆支出
		List<MerchantsTransactionVO> deviceExpenditureList = getByUseType(expenditureList, PublicConstants.USE_TYPE_DEVICE);
		//所有电池支出
		List<MerchantsTransactionVO> batteryExpenditureList = getByUseType(expenditureList, PublicConstants.USE_TYPE_BATTERY);
		//所有电话卡支出
		List<MerchantsTransactionVO> phoneCardExpenditureList = getByUseType(expenditureList, PublicConstants.USE_TYPE_PHONE_CARD);
		//租金收入
		Map<Long, Map<Long, Long>> rentIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_INSTALMENT);
		set(listMap, rentIncomeMap, "rentIncome");
		//以租代购收入
		Map<Long, Map<Long, Long>> fqFeeIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_BUY_INSTALMENT);
		set(listMap, fqFeeIncomeMap, "fqFeeIncome");
		//全款购收入
		Map<Long, Map<Long, Long>> fullPaymentIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_SELL);
		set(listMap, fullPaymentIncomeMap, "fullPaymentIncome");
		//商户保障服务 merchantServicesIncome
		Map<Long, Map<Long, Long>> merchantServicesIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_INSURANCE);
		set(listMap, merchantServicesIncomeMap, "merchantServicesIncome");
		//损耗 lossIncome
		Map<Long, Map<Long, Long>> lossIncomeMap = getItemMoneyTotal(incomeList, masterId, MerchantsTransaction.ITEM_LOSS);
		set(listMap, lossIncomeMap, "lossIncome");
		//押金 depositIncome
		Map<Long, Map<Long, Long>> depositIncomeMap = getItemMoneyTotal(incomeList, masterId, MerchantsTransaction.ITEM_DEPOSIT);
		set(listMap, depositIncomeMap, "depositIncome");
		//还车尾款 returnEndIncome
		Map<Long, Map<Long, Long>> returnEndIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_RETURN_END_MONEY);
		set(listMap, returnEndIncomeMap, "returnEndIncome");
		//寻车费 findMoneyIncome
		Map<Long, Map<Long, Long>> findMoneyIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_FIND);
		set(listMap, findMoneyIncomeMap, "findMoneyIncome");
		//充值 rechargeIncome
		Map<Long, Map<Long, Long>> rechargeIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_RECHARGE);
		set(listMap, rechargeIncomeMap, "rechargeIncome");
		//用车逾期费 delayFeeIncome
		Map<Long, Map<Long, Long>> delayFeeIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_ARREARS);
		set(listMap, delayFeeIncomeMap, "delayFeeIncome");
		//电池逾期费 batteryDelayFeeIncome
		Map<Long, Map<Long, Long>> batteryDelayFeeIncomeMap = getItemMoneyTotal(batteryIncomeList, masterId, MerchantsTransaction.ITEM_ARREARS);
		set(listMap, batteryDelayFeeIncomeMap, "batteryDelayFeeIncome");
		//违章处罚金额 returnTrafficIncome
		Map<Long, Map<Long, Long>> returnTrafficIncomeMap = getItemMoneyTotal(deviceIncomeList, masterId, MerchantsTransaction.ITEM_RETURN_TRAFFIC);
		set(listMap, returnTrafficIncomeMap, "returnTrafficIncome");
		//处理违章服务 returnTrafficServiceIncome
		Map<Long, Map<Long, Long>> returnTrafficServiceIncomeMap =
				deviceIncomeList.stream()
						.filter(e -> e.getTransactionItem() == MerchantsTransaction.ITEM_RETURN_TRAFFIC)
						.collect(Collectors.groupingBy(MerchantsTransactionVO::getMerchantsId,
								Collectors.toMap(MerchantsTransactionVO::getSalesman,
										e -> e.getRateAmount() != null ? e.getRateAmount() : 0L, Long::sum)
						));
		set(listMap, returnTrafficServiceIncomeMap, "returnTrafficServiceIncome");
		//电池租金收入 batteryRentIncome
		Map<Long, Map<Long, Long>> batteryRentIncomeMap = getItemMoneyTotal(batteryIncomeList, masterId, MerchantsTransaction.ITEM_INSTALMENT);
		set(listMap, batteryRentIncomeMap, "batteryRentIncome");
		//还电池尾款收入 returnBatteryEndIncome
		Map<Long, Map<Long, Long>> returnBatteryEndIncomeMap = getItemMoneyTotal(batteryIncomeList, masterId, MerchantsTransaction.ITEM_RETURN_END_MONEY);
		set(listMap, returnBatteryEndIncomeMap, "returnBatteryEndIncome");
		//配件收入
		Map<Long, Map<Long, Long>> partsIncomeMap = getItemMoneyTotal(incomeList, masterId, MerchantsTransaction.ITEM_SHOP_ACCESSORY);
		set(listMap, partsIncomeMap, "partsIncome");
		//骑手装备收入
		Map<Long, Map<Long, Long>> partsEquipmentIncomeMap = getItemMoneyTotal(incomeList, masterId, MerchantsTransaction.ITEM_SHOP);
		set(listMap, partsEquipmentIncomeMap, "partsEquipmentIncome");
		//电话卡分销佣金收入
		Map<Long, Map<Long, Long>> phoneCardDistributionIncomeMap = getItemMoneyTotal(phoneCardIncomeList, masterId, MerchantsTransaction.ITEM_PHONE_CARD_DISTRIBUTION_COMMISSION);
		set(listMap, phoneCardDistributionIncomeMap, "phoneCardDistributionIncome");
		//用户自定义缴费收入
		Map<Long, Map<Long, Long>> userDefinedIncomeMap = getItemMoneyTotal(incomeList, masterId, MerchantsTransaction.ITEM_USER_DEFINED);
		set(listMap, userDefinedIncomeMap, "userDefinedIncome");
		//电话卡推广佣金支出
		Map<Long, Map<Long, Long>> phoneCardGeneralizationExpenditureMap = getItemMoneyTotal(phoneCardExpenditureList, masterId, MerchantsTransaction.ITEM_PHONE_CARD_PROMOTION_COMMISSION);
		set(listMap, phoneCardGeneralizationExpenditureMap, "phoneCardGeneralizationExpenditure");
		//配件支出
		Map<Long, Map<Long, Long>> partsExpenditureMap = getItemMoneyTotal(expenditureList, masterId, MerchantsTransaction.ITEM_SHOP_ACCESSORY);
		set(listMap, partsExpenditureMap, "partsExpenditure");
		//骑手装备支出
		Map<Long, Map<Long, Long>> partsEquipmentExpenditureMap = getItemMoneyTotal(expenditureList, masterId, MerchantsTransaction.ITEM_SHOP);
		set(listMap, partsEquipmentExpenditureMap, "partsEquipmentExpenditure");
		//退押金支出 depositExpenditure
		Map<Long, Map<Long, Long>> depositExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_DEPOSIT);
		set(listMap, depositExpenditureMap, "depositExpenditure");
		//用车分润支出 shareExpenditure
		Map<Long, Map<Long, Long>> shareExpenditureMap;
		if (ago) {
			shareExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_SHARE);
		} else {
			shareExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_RECOMMEND,
					MerchantsTransaction.ITEM_SHARE);
		}
		set(listMap, shareExpenditureMap, "shareExpenditure");
		//退租金支出 longRentExpenditure
		Map<Long, Map<Long, Long>> longRentExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_INSTALMENT);
		set(listMap, longRentExpenditureMap, "longRentExpenditure");
		//技术服务费支出 serviceChargeExpenditure
		Map<Long, Map<Long, Long>> serviceChargeExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_SERVICE_CHARGE);
		set(listMap, serviceChargeExpenditureMap, "serviceChargeExpenditure");
		//取车佣金支出 channelGetExpenditure
		Map<Long, Map<Long, Long>> channelGetExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_CHANNEL_GET);
		set(listMap, channelGetExpenditureMap, "channelGetExpenditure");
		//电池佣金支出 batteryCommissionExpenditure
		Map<Long, Map<Long, Long>> batteryCommissionExpenditureMap = getItemMoneyTotal(batteryExpenditureList, masterId, MerchantsTransaction.ITEM_BATTERY_OUT);
		set(listMap, batteryCommissionExpenditureMap, "batteryCommissionExpenditure");

		//推荐有奖支出 recommendExpenditure
		Map<Long, Map<Long, Long>> recommendExpenditureMap;
		if (ago) {
			recommendExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_RECOMMEND);
		} else {
			recommendExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_SHARE);
		}
		set(listMap, recommendExpenditureMap, "recommendExpenditure");
		//电池分润直接就查11和12 合起来的，使用类型是2的就行了
		//电池分润支出 batteryShareExpenditure
		Map<Long, Map<Long, Long>> batteryShareExpenditureMap = getItemMoneyTotal(batteryExpenditureList, masterId, MerchantsTransaction.ITEM_RECOMMEND,
				MerchantsTransaction.ITEM_SHARE);
		set(listMap, batteryShareExpenditureMap, "batteryShareExpenditure");
		//提现支出 withdrawalExpenditure
		Map<Long, Map<Long, Long>> withdrawalExpenditureMap = getItemMoneyTotal(deviceExpenditureList, masterId, MerchantsTransaction.ITEM_WITHDRAWAL);
		set(listMap, withdrawalExpenditureMap, "withdrawalExpenditure");
	}

	//完成率= （正常完成+超时完成）/总的任务书
	private void setListWorkOrderFinishRate(List<StatisticsMerchantsOperate> list) {
		for (StatisticsMerchantsOperate operate : list) {
			int i = operate.getWorkOrderFinish() + operate.getWorkOrderFinishTimeout();
			operate.setWorkOrderFinishRate(getPercent(i, operate.getWorkOrderAll()));
		}
	}

	/**
	 * 百分比
	 * @param x
	 * @param y
	 * @return
	 */
	public String getPercent(int x, int y) {
		if (x == 0 || y == 0) {
			return "0%";
		}
		double d1 = x * 1.0;
		double d2 = y * 1.0;
		NumberFormat percentInstance = NumberFormat.getPercentInstance();
		// 设置保留几位小数，这里设置的是保留两位小数
		percentInstance.setMinimumFractionDigits(2);
		return percentInstance.format(d1 / d2);
	}

	//结算金额 settlementMoney
	private void setListSettlementMoney(List<StatisticsMerchantsOperate> voList) {
		for (StatisticsMerchantsOperate vo : voList) {
			BigDecimal add = vo.getRentIncome().add(vo.getFullPaymentIncome()).add(vo.getFqFeeIncome())
					.add(vo.getRechargeIncome()).add(vo.getMerchantServicesIncome())
					.add(vo.getDelayFeeIncome()).add(vo.getLossIncome())
					.add(vo.getDepositIncome()).add(vo.getReturnTrafficIncome())
					.add(vo.getReturnTrafficServiceIncome()).add(vo.getReturnEndIncome())
					.add(vo.getReturnBatteryEndIncome()).add(vo.getBatteryDelayFeeIncome())
					.add(vo.getFindMoneyIncome()).add(vo.getBatteryRentIncome());

			BigDecimal reduce = vo.getLongRentExpenditure().add(vo.getDepositExpenditure())
					.add(vo.getRecommendExpenditure()).add(vo.getShareExpenditure())
					.add(vo.getBatteryShareExpenditure())
					.add(vo.getServiceChargeExpenditure()).add(vo.getWithdrawalExpenditure())
					.add(vo.getChannelGetExpenditure())
					.add(vo.getBatteryCommissionExpenditure());
			vo.setSettlementMoney(add.subtract(reduce));
		}

	}

	/**
	 * 按事务操作类型获取
	 * @param list
	 * @param transactionActionType 1 进账 2 出
	 * @return
	 */
	public static List<MerchantsTransactionVO> getByTransactionActionType
	(List<MerchantsTransactionVO> list, int transactionActionType) {
		return list.stream()
				.filter(e -> e.getTransactionActionType() == transactionActionType)
				.collect(Collectors.toList());
	}

	/**
	 * 按使用类型获取
	 * @param list
	 * @param useType 1 车辆 2 电池 3、电话卡
	 * @return
	 */
	private List<MerchantsTransactionVO> getByUseType
	(List<MerchantsTransactionVO> list, int useType) {
		return list.stream()
				.filter(e -> e.getUseType() == useType)
				.collect(Collectors.toList());
	}

	/**
	 * 商户运营统计复杂情况使用
	 * @param list
	 * @param masterId
	 * @param item
	 * @return
	 */
	private Map<Long, Map<Long, Long>> getItemMoneyTotal(List<MerchantsTransactionVO> list, Long masterId, int... item) {
		List<Integer> items = Arrays.stream(item).boxed().collect(Collectors.toList());
		return list.stream().filter(e -> items.contains(e.getTransactionItem()))
				.collect(Collectors.groupingBy(MerchantsTransactionVO::getMerchantsId,
						Collectors.toMap(e -> e.getSalesman().equals(masterId) ? e.getMerchantsId() : e.getSalesman(),
								e -> e.getTransactionAmount() != null ? e.getTransactionAmount() : 0L, Long::sum)
				));
	}

	//用于判断时间在范围内
	private boolean timeIsIn(Date date, Date startDate, Date endDate) {
		return date.getTime() >= startDate.getTime() && date.getTime() <= endDate.getTime();
	}

}
