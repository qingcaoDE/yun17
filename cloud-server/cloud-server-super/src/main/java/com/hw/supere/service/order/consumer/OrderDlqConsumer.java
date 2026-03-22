package com.hw.supere.service.order.consumer;

import com.hw.supere.entity.Order;
import common.mq.service.AbstractDlqMqConsumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.stereotype.Component;

/**
 * @Description 订单创建消息死信队列消费者 处理消费最终失败的订单消息，比如落库备份、发送告警通知、人工补偿
 * @PackageName com.hw.supere.service.order.consumer
 * @Classname OrderDlqConsumer
 * @Author hewen
 * @Date 2026/3/22 21:40
 */
@Slf4j
@Component
@RocketMQMessageListener(
		topic = "%DLQ%order-consumer-group", // 固定格式：%DLQ% + 原消费者组
		consumerGroup = "order-dlq-consumer-group",
		selectorExpression = "*"
)
public class OrderDlqConsumer extends AbstractDlqMqConsumer<Order> {

	@Override
	protected String getTargetConsumerGroup() {
		// 对应原消费失败的消费者组
		return "order-consumer-group";
	}

	@Override
	protected Class<Order> getMessageType() {
		return Order.class;
	}

	@Override
	protected boolean doProcess(Order order) {
		log.error("[死信消息处理] 收到订单消费失败死信消息，订单号：{}", order.getOrderNo());
		// 1. 落库备份，用于人工排查
		// 2. 发送告警通知给运维/开发人员
		// 3. 执行补偿逻辑（如果可以）
		return true;
	}

}
