package com.hw.system.service.statistics.impl;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.common.core.entity.common.StatisticsYesCar;
import com.hw.common.core.web.entity.Response;
import com.hw.common.redis.service.RedisService;
import com.hw.system.mapper.common.StatisticsYesCarMapper;
import com.hw.system.service.statistics.StatisticsYesCarService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @Description (昨日车辆数据统计service实现类)
 * @PackageName com.hw.statistics.service.impl
 * @Classname StatisticsYesCarServiceImpl
 * @Author hewen
 * @Date 2022/11/22 11:53
 */
@Slf4j
@Service
public class StatisticsYesCarServiceImpl extends ServiceImpl<StatisticsYesCarMapper, StatisticsYesCar> implements StatisticsYesCarService {

	@Resource
	private RedisService redisService;

	@Override
	public Response get(Long merchantsId) {
		try {
			StatisticsYesCar entity;
			entity = redisService.getObject("1", StatisticsYesCar.class);
			//redis中不存在去sql中查询
			if (entity == null) {
				LambdaQueryWrapper<StatisticsYesCar> wrapper = new LambdaQueryWrapper<>();
				wrapper.eq(StatisticsYesCar::getMerchantsId, merchantsId);
				// 获取昨天日期
				String yesterday = DateUtil.format(DateUtil.yesterday(), DatePattern.PURE_DATE_PATTERN);
				wrapper.eq(StatisticsYesCar::getYesterday, yesterday);
				StatisticsYesCar one = this.getBaseMapper().selectOne(wrapper);
				//sql不存在 全部默认值处理
				if (one == null) {
					entity = new StatisticsYesCar();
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
