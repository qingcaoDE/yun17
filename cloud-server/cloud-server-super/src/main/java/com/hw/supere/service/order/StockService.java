package com.hw.supere.service.order;

/**
 * @Description 描述
 * @PackageName com.hw.supere.service.consumer
 * @Classname StockService
 * @Author hewen
 * @Date 2026/3/22 21:31
 */
public interface StockService {

	boolean deductStock(Long skuId, int quantity);

}
