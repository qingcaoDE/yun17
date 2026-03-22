package com.hw.supere.service.order.consumer;


import com.hw.supere.entity.Order;
import com.hw.supere.service.order.OrderService;
import common.mq.service.AbstractMqConsumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Description 延迟消息消费者，30分钟后执行订单超时检查
 * @PackageName com.hw.supere.service.order.consumer
 * @Classname OrderTimeoutConsumer
 * @Author hewen
 * @Date 2026/3/22 20:30
 */
@Slf4j
@Component
@RocketMQMessageListener(
		topic = "order-timeout-topic",
		consumerGroup = "order-timeout-consumer-group",
		selectorExpression = "order-timeout-check"
)
public class OrderTimeoutConsumer extends AbstractMqConsumer<Order> {

	@Autowired
	private OrderService orderService;

	@Override
	protected Class<Order> getMessageType() {
		return Order.class;
	}

	@Override
	protected boolean doProcess(Order order) {
		log.info("执行订单超时检查，订单号：{}", order.getOrderNo());
		// 查询订单当前状态，如果还是未支付，就取消订单、回滚库存
		return orderService.cancelOrderIfTimeout(order.getOrderNo());
	}
}
