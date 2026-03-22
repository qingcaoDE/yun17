package com.hw.system.service.statistics;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.StatisticsMerchantsOperate;
import com.hw.system.req.statistics.StatisticsMerchantsOperateListReq;
import com.hw.system.vo.statistics.StatisticsMerchantsOperateVO;
import com.hw.system.vo.statistics.TableDataMerchantsOperateInfo;

/**
 * @Description 商户运营统计service
 * @PackageName com.hw.system.service.statistics
 * @Classname StatisticsMerchantsOperateService
 * @Author hewen
 * @Date 2023/8/16 10:26
 */
public interface StatisticsMerchantsOperateService
		extends IService<StatisticsMerchantsOperate> {

	TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getGroupList(StatisticsMerchantsOperateListReq req);

	TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getList(StatisticsMerchantsOperateListReq req);

}
