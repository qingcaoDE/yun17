package com.hw.system.service.statistics.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.StatisticsCar;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.date.DateUtils;
import com.hw.common.redis.service.RedisService;
import com.hw.system.mapper.common.StatisticsCarMapper;
import com.hw.system.service.statistics.StatisticsCarService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;

/**
 * @Description (车辆各状态数据统计service实现类)
 * @PackageName com.hw.statistics.service.impl
 * @Classname StatisticsCarServiceImpl
 * @Author hewen
 * @Date 2022/11/22 11:38
 */
@Slf4j
@Service
public class StatisticsCarServiceImpl extends ServiceImpl<StatisticsCarMapper, StatisticsCar> implements StatisticsCarService {

	@Resource
	private RedisService redisService;

	@Override
	public Response getStatus(Long merchantsId) {
		try {
			StatisticsCar entity;
			entity = redisService.getObject("1", StatisticsCar.class);
			//redis中不存在去sql中查询
			if (entity == null) {
				LambdaQueryWrapper<StatisticsCar> wrapper = new LambdaQueryWrapper<>();
				wrapper.eq(StatisticsCar::getMerchantsId, merchantsId);
				// 获取昨天日期
				String yesterday = DateUtils.format(DateUtils.addDay(new Date(), -1), DateUtils.DATE_YYYYMMDD);
				wrapper.eq(StatisticsCar::getYesterday, yesterday);
				StatisticsCar one = this.getOne(wrapper);
				//sql不存在 全部默认值处理
				if (one == null) {
					entity = new StatisticsCar();
					entity.setDefault();
				} else {
					entity = one;
				}
			}
			return Response.success(entity);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return Response.error();
	}

}
