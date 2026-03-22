package com.hw.supere.service.common;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.web.entity.Response;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.vo.MerchantsVo;
import com.hw.common.core.vo.common.UserAreaTypesVO;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.supere.vo.statistics.StatisticsMerchantsVo;
import com.hw.supere.vo.system.AreaVO;

import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 商户（车行）(TMerchants)表服务接口
 *
 * @author caineng
 * @since 2022-05-23 11:16:47
 */
public interface IMerchantsService extends IService<Merchants> {

	//查询数据分页列表
	IPage<MerchantsVo> findMerchantsListPage(MerchantsVo vo);

	/**
	 * @Description (商户列表导出)
	 * @Date 2023/1/3 10:00
	 * @param merchantsVo
	 * @param response
	 * @Return void
	 * @Throws
	 * @Author hewen
	 */
	void exportExcel(MerchantsVo merchantsVo, HttpServletResponse response);

	//查询数据分页列表
	IPage<MerchantsVo> findMerchantsAccountListPage(QueryRequest request);

	List<StatisticsMerchantsVo> getStatisticMerchants(QueryRequest request);

	/**
	 * @Description (针对新增系统用户时的查询对应商户列表)
	 * @Date 2022/12/2 16:12
	 * @param merchantTypes
	 * @param areaTypeList
	 * @param pageNum
	 * @param pageSize
	 * @Return com.hw.web.page.TableDataInfo<com.hw.vo.system.AreaVO>
	 * @Throws
	 * @Author hewen
	 */
	TableDataInfo<AreaVO> getListByUserArea(List<Integer> merchantTypes, List<UserAreaTypesVO> areaTypeList,
	                                        int pageNum, int pageSize);

	/**
	 * @Description (新增商户)
	 * @Date 2022/12/3 15:28
	 * @param vo
	 * @Return com.hw.entity.MyResponse
	 * @Throws
	 * @Author hewen
	 */
	Response add(MerchantsVo vo);

	/**
	 * @Description (修改商户)
	 * @Date 2022/12/3 15:34
	 * @param vo
	 * @Return com.hw.entity.MyResponse
	 * @Throws
	 * @Author hewen
	 */
	Response edit(MerchantsVo vo);

}

