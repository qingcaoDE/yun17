package com.hw.system.service.statistics;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.common.core.entity.common.CooperationPartner;
import com.hw.common.core.entity.common.Device;
import com.hw.common.core.entity.common.Merchants;
import com.hw.common.core.entity.common.StatisticsMerchantsOperateInfos;
import com.hw.common.core.vo.device.ReturnDeviceVO;
import com.hw.common.core.vo.merchants.MerchantsTransactionVO;
import com.hw.common.core.vo.order.UserOrderVo;

import java.util.Date;
import java.util.List;

/**
 * @Description 商户运营统计service
 * @PackageName com.hw.system.service.statistics
 * @Classname StatisticsMerchantsOperateService
 * @Author hewen
 * @Date 2023/8/16 10:26
 */
public interface StatisticsMerchantsOperateInfosService extends IService<StatisticsMerchantsOperateInfos> {

    void handleHistory(Merchants merchants);

    void handleNewUserOrder(List<UserOrderVo> orderList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList);

    void handleReturn(List<ReturnDeviceVO> returnList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList);

    void handleDevice(List<Device> deviceList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList);

    void handleTransaction(List<MerchantsTransactionVO> merchantsTransactionList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList);

    void handleCooperationPartners(List<CooperationPartner> partnerList, Date date, List<StatisticsMerchantsOperateInfos> operateInfosList, String field);

    void batchSave(List<StatisticsMerchantsOperateInfos> statisticsMerchantsOperateInfos);

    void collectTotalInfos(List<StatisticsMerchantsOperateInfos> operateInfosList);
}
