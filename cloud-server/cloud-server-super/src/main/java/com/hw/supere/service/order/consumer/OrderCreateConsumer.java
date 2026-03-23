package com.hw.supere.service.order.consumer;


import com.hw.supere.entity.Order;
import common.mq.config.MQConstants;
import common.mq.service.AbstractMqConsumer;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.stereotype.Component;

/**
 * @Description 订单创建消息消费者
 * @PackageName com.hw.supere.service.consumer
 * @Classname OrderCreateConsumer
 * @Author hewen
 * @Date 2026/3/22 16:35
 */
@Slf4j
@Component
@RocketMQMessageListener(
		topic = MQConstants.ORDER_TOPIC + "${spring.profiles.active}", // 监听的主题
		consumerGroup = MQConstants.ORDER_CONSUMER_GROUP + "${spring.profiles.active}", // 消费者组（必须全局唯一）
		selectorExpression = MQConstants.ORDER_CREATE_TAG + "${spring.profiles.active}" // 只消费tag为order-create的消息
)
public class OrderCreateConsumer extends AbstractMqConsumer<Order> {

	@Override
	protected Class<Order> getMessageType() {
		// 指定消息体的类型
		return Order.class;
	}

	@Override
	protected boolean doProcess(Order order) {
		// 这里写你的业务消费逻辑
		log.info("收到订单创建消息，订单号：{}", order.getOrderNo());
		// 比如：扣减库存、发送短信通知、更新统计数据等

		// 返回true=消费成功，false=消费失败，触发重试
		return true;
	}
}
