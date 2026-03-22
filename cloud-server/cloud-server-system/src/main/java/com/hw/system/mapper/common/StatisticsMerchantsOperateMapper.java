package com.hw.system.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.entity.common.StatisticsMerchantsOperate;
import com.hw.system.req.statistics.StatisticsMerchantsOperateListReq;
import com.hw.system.vo.statistics.StatisticsMerchantsOperateVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description 商户运营统计mapper
 * @PackageName com.hw.system.mapper.statistics
 * @Classname StatisticsMerchantsOperateMapper
 * @Author hewen
 * @Date 2023/8/16 10:24
 */
public interface StatisticsMerchantsOperateMapper extends BaseMapper<StatisticsMerchantsOperate> {

	IPage<Long> getGroupList(@Param("req") StatisticsMerchantsOperateListReq req,
	                         Page<StatisticsMerchantsOperateVO> page);

	IPage<StatisticsMerchantsOperateVO> getList(@Param("req") StatisticsMerchantsOperateListReq req,
	                                            Page<StatisticsMerchantsOperateVO> page);

	List<StatisticsMerchantsOperateVO> getList(@Param("req") StatisticsMerchantsOperateListReq req);

}
