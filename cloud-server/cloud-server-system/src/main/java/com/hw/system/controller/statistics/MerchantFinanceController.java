package com.hw.system.controller.statistics;

import com.hw.common.core.annotation.RequestJson;
import com.hw.common.core.web.page.TableDataInfo;
import com.hw.system.service.statistics.MerchantFinanceService;
import com.hw.system.vo.statistics.MerchantFinanceVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;

/**
 * @Description (商户财务控制层)
 * @PackageName com.hw.supere.controller.statistics
 * @Classname MerchantFinanceController
 * @Author hewen
 * @Date 2023/3/31 21:22
 */
@Slf4j
@RestController
@RequestMapping("/merchantFinance")
public class MerchantFinanceController {

    @Resource
    private MerchantFinanceService merchantFinanceService;

    /**
     * @Description (商户财务列表)
     * @Date 2023/4/1 10:23
     * @param merchantsName
     * @param merchantsType
     * @param startTime
     * @param endTime
     * @param payType
     * @param pageNum
     * @param pageSize
     * @Return com.hw.core.web.page.TableDataInfo<com.hw.supere.vo.statistics.MerchantFinanceVO>
     * @Throws
     * @Author hewen
     */
    @PostMapping("/getList")
    public TableDataInfo<MerchantFinanceVO> getList(@RequestJson(value = "merchantsName") String merchantsName,
                                                    @RequestJson(value = "merchantsType") Integer merchantsType,
                                                    @RequestJson(value = "startTime") String startTime,
                                                    @RequestJson(value = "endTime") String endTime,
                                                    @RequestJson(value = "payType", required = true) Integer payType,
                                                    @RequestJson(value = "pageNum", required = true) int pageNum,
                                                    @RequestJson(value = "pageSize", required = true) int pageSize) {
        return merchantFinanceService.getList(merchantsName, merchantsType, startTime, endTime, payType, pageNum, pageSize);
    }

    /**
     * @Description (商户财务列表导出)
     * @Date 2023/4/1 10:23
     * @param merchantsName
     * @param merchantsType
     * @param startTime
     * @param endTime
     * @param payType
     * @param pageNum
     * @param pageSize
     * @param response
     * @Return void
     * @Throws
     * @Author hewen
     */
    @GetMapping("/exportData")
    public void exportData(@RequestJson(value = "merchantsName") String merchantsName,
                           @RequestJson(value = "merchantsType") Integer merchantsType,
                           @RequestJson(value = "startTime") String startTime,
                           @RequestJson(value = "endTime") String endTime,
                           @RequestJson(value = "payType", required = true) Integer payType,
                           @RequestJson(value = "pageNum", required = true) int pageNum,
                           @RequestJson(value = "pageSize", required = true) int pageSize,
                           HttpServletResponse response) {
        merchantFinanceService.exportData(merchantsName, merchantsType, startTime, endTime, payType, pageNum, pageSize, response);
    }

}
