package com.hw.supere.service.order.consumer;

import com.hw.supere.entity.Order;
import com.hw.supere.service.order.StockService;
import common.mq.service.AbstractMqConsumer;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.stereotype.Component;

/**
 * @Description 库存服务消费事务消息，扣减库存（保证最终一致性）
 * @PackageName com.hw.supere.service.order.consumer
 * @Classname StockDeductConsumer
 * @Author hewen
 * @Date 2026/3/22 20:32
 */
@Slf4j
@Component
@RocketMQMessageListener(
		topic = "order-transaction-topic",
		consumerGroup = "stock-deduct-consumer-group",
		selectorExpression = "order-create"
)
public class StockDeductConsumer extends AbstractMqConsumer<Order> {

	@Resource
	private StockService stockService;

	@Override
	protected Class<Order> getMessageType() {
		return Order.class;
	}

	@Override
	protected boolean doProcess(Order order) {
		log.info("收到订单创建事务消息，开始扣减库存，订单号：{}", order.getOrderNo());
		return stockService.deductStock(order.getSkuId(), order.getQuantity());
	}

}
