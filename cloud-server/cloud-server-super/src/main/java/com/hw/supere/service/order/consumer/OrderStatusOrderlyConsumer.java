package com.hw.supere.service.order.consumer;

import com.hw.supere.entity.Order;
import common.mq.service.AbstractOrderlyMqConsumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.ConsumeMode;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.stereotype.Component;

/**
 * @Description 订单状态流转顺序消费者 保证同一订单的状态消息严格按创建→支付→完成的顺序消费
 * @PackageName com.hw.supere.service.consumer
 * @Classname OrderStatusOrderlyConsumer
 * @Author hewen
 * @Date 2026/3/22 20:22
 */
@Slf4j
@Component
@RocketMQMessageListener(
		topic = "order-status-topic",
		consumerGroup = "order-status-consumer-group",
		selectorExpression = "status-change",
		consumeMode = ConsumeMode.ORDERLY, // 必须指定顺序消费模式
		messageModel = MessageModel.CLUSTERING // 集群模式，保证同一队列只有一个消费者消费
)
public class OrderStatusOrderlyConsumer extends AbstractOrderlyMqConsumer<Order> {

	@Override
	protected Class<Order> getMessageType() {
		return Order.class;
	}

	@Override
	protected boolean doProcess(Order order) {
		log.info("收到订单状态变更消息，订单号：{}，当前状态：{}", order.getOrderNo(), order.getStatus());
		// 顺序执行订单状态流转逻辑，保证不会出现先收到支付完成、再收到订单创建的情况
		switch (order.getStatus()) {
			case 1:
				// 订单创建后的处理
				break;
			case 2:
				// 订单支付后的处理
				break;
			case 3:
				// 订单完成后的处理
				break;
		}
		return true;
	}

}
