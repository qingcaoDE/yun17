package com.hw.system.controller.statistics;

import com.hw.common.core.utils.export.ExcelUtil;
import com.hw.system.req.statistics.StatisticsMerchantsOperateListReq;
import com.hw.system.service.statistics.StatisticsMerchantsOperateService;
import com.hw.system.vo.statistics.StatisticsMerchantsOperateVO;
import com.hw.system.vo.statistics.TableDataMerchantsOperateInfo;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @Description 商户经营统计数据
 * @PackageName com.hw.system.controller.statistics
 * @Classname StatisticsMerchantsOperateController
 * @Author hewen
 * @Date 2023/8/24 11:48
 */
@RestController
@RequestMapping("/statistics/merchantsOperate")
public class StatisticsMerchantsOperateController {

	@Resource
	private StatisticsMerchantsOperateService statisticsMerchantsOperateService;

	/**
	 * @Description 获取列表已分组
	 * @Date 2023/8/31 15:45
	 * @param req
	 * @Throws
	 * @Author hewen
	 */
	@PostMapping("/getGroupList")
	public TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getGroupList(@RequestBody StatisticsMerchantsOperateListReq req) {
		return statisticsMerchantsOperateService.getGroupList(req);
	}

	@GetMapping("/getGroupListExportData")
	public void getGroupListExportData(StatisticsMerchantsOperateListReq req, HttpServletResponse response) {
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> dataInfo = getGroupList(req);
		String name;
		if (req.getDimension() == 1) {
			name = "商户运营数据统计（城市维度）";
		} else {
			name = "商户运营数据统计（业务员维度）";
		}
		//添加最后一条数据
		dataInfo.getData().add(dataInfo.getStatistics());
		if (req.getDimension() == 1) {
			ExcelUtil.autoExport(response, name, dataInfo.getData(), "salesmanName");
		} else {
			ExcelUtil.autoExport(response, name, dataInfo.getData());
		}
	}

	@PostMapping("/getList")
	public TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO>
	getList(@RequestBody StatisticsMerchantsOperateListReq req) {
		return statisticsMerchantsOperateService.getList(req);
	}

	@GetMapping("/exportData")
	public void exportData(StatisticsMerchantsOperateListReq req, HttpServletResponse response) {
		TableDataMerchantsOperateInfo<StatisticsMerchantsOperateVO> dataInfo = getList(req);
		String name;
		if (req.getDimension() == 1) {
			name = "商户运营数据统计（城市维度）";
		} else {
			name = "商户运营数据统计（业务员维度）";
		}
		//添加最后一条数据
		dataInfo.getData().add(dataInfo.getStatistics());
		if (req.getDimension() == 1) {
			ExcelUtil.autoExport(response, name, dataInfo.getData(), "salesmanName");
		} else {
			ExcelUtil.autoExport(response, name, dataInfo.getData());
		}
	}

}
