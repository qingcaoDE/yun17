package com.hw.supere.service.order.consumer;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hw.supere.entity.Order;
import com.hw.supere.mapper.order.OrderMapper;
import common.mq.service.AbstractMqTransactionListener;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionState;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

/**
 * @Description 事务监听器实现（订单服务专属）
 * @PackageName com.hw.supere.service.order.consumer
 * @Classname OrderTransactionListener
 * @Author hewen
 * @Date 2026/3/22 21:21
 */
@Slf4j
@Component
@RocketMQTransactionListener(
		rocketMQTemplateBeanName = "order-transaction-producer"
)
public class OrderTransactionListener extends AbstractMqTransactionListener {

	@Resource
	private ObjectMapper objectMapper;

	@Resource
	private OrderMapper orderMapper;

	@Override
	protected boolean doLocalTransaction(Message message, Object arg) {
		try {
			// 反序列化订单消息
			String payload = new String((byte[]) message.getPayload());
			Order order = objectMapper.readValue(payload, Order.class);
			// 执行本地事务：创建订单（带数据库事务）
			return orderMapper.insert(order) > 0;
		} catch (Exception e) {
			log.error("订单本地事务执行失败", e);
			return false;
		}
	}

	@Override
	protected RocketMQLocalTransactionState checkLocalTransactionState(Message message) {
		try {
			String payload = new String((byte[]) message.getPayload());
			Order order = objectMapper.readValue(payload, Order.class);
			LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<>();
			wrapper.eq(Order::getOrderNo, order.getOrderNo());
			// 查询本地订单是否存在
			Order existOrder = orderMapper.selectOne(wrapper);
			if (existOrder != null) {
				// 订单存在，事务提交成功
				return RocketMQLocalTransactionState.COMMIT;
			} else {
				// 订单不存在，事务回滚
				return RocketMQLocalTransactionState.ROLLBACK;
			}
		} catch (Exception e) {
			log.error("订单事务回查失败", e);
			// 异常时返回未知，等待下次回查
			return RocketMQLocalTransactionState.UNKNOWN;
		}
	}

}