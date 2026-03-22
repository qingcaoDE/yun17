package com.hw.supere.mapper.common;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hw.common.core.utils.datahandle.QueryRequest;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.vo.MerchantsVo;
import com.hw.supere.vo.statistics.StatisticsMerchantsVo;
import com.hw.supere.vo.system.UserAreaVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 商户（车行）(TMerchants)表数据库访问层
 *
 * @author caineng
 * @since 2022-05-23 11:16:43
 */
public interface MerchantsMapper extends BaseMapper<Merchants> {

    //查询数据分页列表
    IPage<MerchantsVo> findMerchantsListPage(Page<MerchantsVo> page,
                                             @Param("req") MerchantsVo entity,
                                             @Param("merchants") List<Long> merchants);

    List<MerchantsVo> findMerchantsListPage(@Param("req") MerchantsVo entity,
                                            @Param("merchants") List<Long> merchants);

    //查询数据分页列表
    IPage<MerchantsVo> findMerchantsAccountListPage(Page<MerchantsVo> page, @Param("obj") QueryRequest request);


    List<StatisticsMerchantsVo> getStatisticMerchants(@Param("obj") QueryRequest request);

    /**
     * @Description (根据省份或者城市 以及商户类型获取对应的所有用户)
     * @Date 2022/12/2 17:10
     * @param province
     * @param city
     * @param merchantTypes
     * @Return java.util.List<com.hw.vo.system.UserAreaVO>
     * @Throws
     * @Author hewen
     */
    List<UserAreaVO> getListByAreaTypeAndMerchantTypes(@Param("province") String province,
                                                       @Param("city") String city,
                                                       @Param("merchantTypes") List<Integer> merchantTypes);

}

