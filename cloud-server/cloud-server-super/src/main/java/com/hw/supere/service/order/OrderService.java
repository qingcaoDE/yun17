package com.hw.supere.service.order;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hw.supere.entity.Order;

/**
 * @Description 描述
 * @PackageName com.hw.supere.service.order
 * @Classname OrderService
 * @Author hewen
 * @Date 2026/3/22 16:22
 */
public interface OrderService extends IService<Order> {

	void createOrder(Order order);

	boolean cancelOrderIfTimeout(String orderNo);

	void createOrderWithTransaction(Order order);

}
