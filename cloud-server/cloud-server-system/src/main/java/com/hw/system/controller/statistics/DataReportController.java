package com.hw.system.controller.statistics;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hw.common.core.annotation.RequestJson;
import com.hw.common.core.entity.common.SystemUser;
import com.hw.common.core.utils.bean.StringUtils;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.date.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/dataReport")
@Slf4j
public class DataReportController {

	@PostMapping("/statistic")
	public Response statistic(@RequestJson("salesmanId") Long salesmanId,
	                          @RequestJson("start") String start,
	                          @RequestJson("end") String end) {
		if (StringUtils.isBlank(start) ^ StringUtils.isBlank(end)) {
			return Response.error("开始时间和结束时间请同步填写");
		}
		DateFormat df = new SimpleDateFormat(DateUtils.DATE_YYYYMMDD);
		df.setLenient(false);//表示严格验证
		if (StringUtils.isNotBlank(start) && StringUtils.isNotBlank(end)) {
			try {
				Date startTime = df.parse(start);
				Date endTime = df.parse(end);
				if (startTime.getTime() > endTime.getTime()) {
					return Response.error("开始时间不能小于结束时间");
				}
			} catch (ParseException e) {
				return Response.error("日期格式错误");
			}
		} else {
			end = df.format(new Date());
			start = df.format(DateUtils.addDay(new Date(), -30));
		}
		SystemUser user = new SystemUser();
		if (user == null) {
			return Response.error("请登陆后操作");
		}
		Integer dataPermissions = user.getDataPermissions();
		salesmanId = user.getType() == SystemUser.CHILD_ACCOUNT && (Objects.isNull(dataPermissions) || dataPermissions == 1)
				? user.getId()
				: salesmanId == null ? -1 : salesmanId;
		LambdaQueryWrapper<Object> wrapper = new LambdaQueryWrapper<>();
		List<Object> list = new ArrayList<>();
		LambdaQueryWrapper<Object> wrapperInfos = new LambdaQueryWrapper<>();
		List<Object> infosList = new ArrayList<>();
		Object operate = new Object();
		collectData(operate, list, infosList);
		return Response.success(operate);
	}

	private void collectData(Object operate, List<Object> list,
	                         List<Object> infosList) {
		long start = System.currentTimeMillis();
		if (CollectionUtils.isEmpty(list)) {
			setDefault(operate);
			return;
		}
		Object infos = new Object();
		collectInfos(infos, infosList);
		Object recentOperate = list.get(0);
//		int rentNew = list.stream().mapToInt(Object::getClass).sum();
//		operate.setRentNew(rentNew);
		// ------资金---------
		// 收入
		BigDecimal rentIncome = new BigDecimal(0);
		for (Object s : list) {
			// 收入
			rentIncome = rentIncome.add(new BigDecimal("1"));
		}
		long end = System.currentTimeMillis();
		log.info("处理数据耗时：{}", end - start);
	}

	private void collectInfos(Object infos, List<Object> infosList) {
		if (CollectionUtils.isEmpty(infosList)) return;
		// 新租数
		List<Long> rentNewIds = Lists.newArrayList();
		// 退租数
		List<Long> rentOutIds = Lists.newArrayList();
		for (Object o : infosList) {
//			if (StringUtils.isNotBlank(o.getFreeIds())) {
//				freeIds.addAll(JSONArray.parseArray(o.getFreeIds(), Long.class));
//			}
		}
//		infos.setRentOutIds(JSONArray.toJSONString(rentOutIds));
//		infos.setRentNewIds(JSONArray.toJSONString(rentNewIds));
	}

	private void setDefault(Object operate) {
		Set<String> exceptWords = new HashSet<>();
		exceptWords.add("serialVersionUID");
		exceptWords.add("id");
		exceptWords.add("merchantsId");
		exceptWords.add("salesman");
		exceptWords.add("createTime");
		exceptWords.add("endDay");
		Class<Object> clz = Object.class;
		Field[] fields = clz.getDeclaredFields();
		if (fields.length <= 0) {
			return;
		}
		try {
			for (Field field : fields) {
				String name = field.getName();
				if (exceptWords.contains(name)) {
					continue;
				}
				Class<?> fieldType = field.getType();
				String methodName = "set" + name.substring(0, 1).toUpperCase(Locale.ROOT) + name.substring(1);
				Method method = clz.getMethod(methodName, fieldType);
				if (fieldType == Integer.class) {
					method.invoke(operate, 0);
				} else if (fieldType == BigDecimal.class) {
					method.invoke(operate, new BigDecimal(0));
				} else if (fieldType == String.class) {
					method.invoke(operate, "0");
				}
			}
		} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
			log.error("Object setDefault error, ", e);
		}
	}

}
