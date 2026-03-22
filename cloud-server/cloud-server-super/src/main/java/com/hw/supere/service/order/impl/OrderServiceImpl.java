package com.hw.supere.service.order.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hw.supere.entity.Order;
import com.hw.supere.mapper.order.OrderMapper;
import com.hw.supere.service.order.OrderService;

import com.hw.supere.service.order.consumer.OrderTransactionListener;
import common.mq.service.MqSendService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @Description 描述
 * @PackageName com.hw.supere.service.order.impl
 * @Classname OrderServiceImpl
 * @Author hewen
 * @Date 2026/3/22 16:22
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

	// 直接注入MQ发送工具，开箱即用
	private final MqSendService mqSendService;

	private final OrderTransactionListener orderTransactionListener;

	public void createOrder(Order order) {
		// 1. 订单创建业务逻辑
		System.out.println("订单创建成功，订单号：" + order.getOrderNo());

		// 2. 同步发送订单创建消息
		mqSendService.syncSend(
				"order-topic",
				"order-create",
				order
		);

		// 3. 异步发送日志消息（不阻塞主线程）
		mqSendService.asyncSend(
				"log-topic",
				"order-operate",
				"订单" + order.getOrderNo() + "创建成功"
		);

		// 3. RocketMQ 5.x+ 可直接用定时消息，更灵活
		 long deliverTime = System.currentTimeMillis() + 30 * 60 * 1000;
		 mqSendService.syncSendTimer("order-timeout-topic", "order-timeout-check", order, deliverTime);
	}

	@Override
	public boolean cancelOrderIfTimeout(String orderNo) {
		return false;
	}

	@Override
	public void createOrderWithTransaction(Order order) {
		// 发送事务消息，保证订单创建和消息发送的原子性
		mqSendService.sendMessageInTransaction(
				"order-transaction-topic",
				"order-create",
				order,
				orderTransactionListener
		);
	}
}
