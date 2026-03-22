package com.hw.supere.service.order.impl;

import com.hw.supere.service.order.StockService;
import org.springframework.stereotype.Service;

/**
 * @Description 描述
 * @PackageName com.hw.supere.service.order.impl
 * @Classname StockServiceImpl
 * @Author hewen
 * @Date 2026/3/22 21:39
 */
@Service
public class StockServiceImpl implements StockService {

	@Override
	public boolean deductStock(Long skuId, int quantity) {
		return false;
	}

}
