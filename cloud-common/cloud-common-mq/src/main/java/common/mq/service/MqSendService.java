package common.mq.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import common.mq.config.MqProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.client.producer.TransactionSendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.apache.rocketmq.spring.support.RocketMQHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

/**
 * @Description MQ消息发送统一封装
 * @PackageName common.mq.service
 * @Classname MqSendService
 * @Author hewen
 * @Date 2026/3/22 15:56
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class MqSendService {

	private final RocketMQTemplate rocketMQTemplate;

	private final MqProperties mqProperties;

	private final ObjectMapper objectMapper;

	/**
	 * 同步发送消息（最常用）
	 */
	public SendResult syncSend(String topic, String tag, Object payload) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload)).build();
			SendResult result = rocketMQTemplate.syncSend(destination, message, mqProperties.getSendTimeout());
			log.info("[MQ发送成功] topic:{}, tag:{}, msgId:{}", topic, tag, result.getMsgId());
			return result;
		} catch (JsonProcessingException e) {
			log.error("[MQ消息序列化失败] topic:{}, tag:{}", topic, tag, e);
			throw new RuntimeException("消息序列化失败", e);
		} catch (Exception e) {
			log.error("[MQ发送失败] topic:{}, tag:{}", topic, tag, e);
			throw new RuntimeException("消息发送失败", e);
		}
	}

	/**
	 * 异步发送消息（不阻塞主线程）
	 */
	public void asyncSend(String topic, String tag, Object payload) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload)).build();
			rocketMQTemplate.asyncSend(destination, message, new SendCallback() {
				@Override
				public void onSuccess(SendResult sendResult) {
					log.info("[MQ异步发送成功] topic:{}, tag:{}, msgId:{}", topic, tag, sendResult.getMsgId());
				}

				@Override
				public void onException(Throwable e) {
					log.error("[MQ异步发送失败] topic:{}, tag:{}", topic, tag, e);
				}
			}, mqProperties.getSendTimeout());
		} catch (JsonProcessingException e) {
			log.error("[MQ消息序列化失败] topic:{}, tag:{}", topic, tag, e);
		}
	}

	/**
	 * 单向发送（不等待响应，日志/监控等非核心场景）
	 */
	public void sendOneWay(String topic, String tag, Object payload) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload)).build();
			rocketMQTemplate.sendOneWay(destination, message);
			log.debug("[MQ单向发送完成] topic:{}, tag:{}", topic, tag);
		} catch (Exception e) {
			log.error("[MQ单向发送失败] topic:{}, tag:{}", topic, tag, e);
		}
	}

	// ==================== 新增：顺序消息发送 ====================

	/**
	 * 分区顺序消息（生产最常用，同一hashKey的消息会发送到同一个队列，保证严格顺序）
	 * @param hashKey 分区键（比如订单号、用户ID，保证同一业务的消息用同一个key）
	 */
	public SendResult syncSendOrderly(String topic, String tag, Object payload, String hashKey) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload)).build();
			SendResult result = rocketMQTemplate.syncSendOrderly(destination, message, hashKey, mqProperties.getSendTimeout());
			log.info("[MQ顺序消息发送成功] topic:{}, tag:{}, hashKey:{}, msgId:{}", topic, tag, hashKey, result.getMsgId());
			return result;
		} catch (Exception e) {
			log.error("[MQ顺序消息发送失败] topic:{}, tag:{}, hashKey:{}", topic, tag, hashKey, e);
			throw new RuntimeException("顺序消息发送失败", e);
		}
	}

	// ==================== 新增：延迟消息发送 ====================

	/**
	 * 同步发送延迟消息（固定等级，兼容RocketMQ 4.x/5.x）
	 * @param delayLevel 延迟等级（1-18，对应配置里的说明）
	 */
	public SendResult syncSendDelay(String topic, String tag, Object payload, int delayLevel) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload))
					.setHeader(RocketMQHeaders.DELAY, delayLevel)
					.build();
			SendResult result = rocketMQTemplate.syncSend(destination, message, mqProperties.getSendTimeout());
			log.info("[MQ延迟消息发送成功] topic:{}, tag:{}, delayLevel:{}, msgId:{}", topic, tag, delayLevel, result.getMsgId());
			return result;
		} catch (Exception e) {
			log.error("[MQ延迟消息发送失败] topic:{}, tag:{}, delayLevel:{}", topic, tag, delayLevel, e);
			throw new RuntimeException("延迟消息发送失败", e);
		}
	}

	/**
	 * 同步发送定时消息（RocketMQ 5.x+ 专属，支持自定义毫秒级定时时间）
	 * @param deliverTime 消息投递时间戳（毫秒，比如 System.currentTimeMillis() + 30*60*1000 表示30分钟后投递）
	 */
	public SendResult syncSendTimer(String topic, String tag, Object payload, long deliverTime) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload))
					.setHeader(RocketMQHeaders.DELAY, deliverTime)
					.build();
			SendResult result = rocketMQTemplate.syncSend(destination, message, mqProperties.getSendTimeout());
			log.info("[MQ定时消息发送成功] topic:{}, tag:{}, deliverTime:{}, msgId:{}", topic, tag, deliverTime, result.getMsgId());
			return result;
		} catch (Exception e) {
			log.error("[MQ定时消息发送失败] topic:{}, tag:{}, deliverTime:{}", topic, tag, deliverTime, e);
			throw new RuntimeException("定时消息发送失败", e);
		}
	}

	/**
	 * 发送事务消息（保证本地事务和消息发送的原子性）
	 * @param transactionListener 事务监听器（业务服务实现本地事务+回查逻辑）
	 */
	public TransactionSendResult sendMessageInTransaction(String topic, String tag, Object payload, Object transactionListener) {
		String destination = buildDestination(topic, tag);
		try {
			Message<String> message = MessageBuilder.withPayload(objectMapper.writeValueAsString(payload)).build();
			TransactionSendResult result = rocketMQTemplate.sendMessageInTransaction(destination, message, transactionListener);
			log.info("[MQ事务消息发送成功] topic:{}, tag:{}, localState:{}, msgId:{}",
					topic, tag, result.getLocalTransactionState(), result.getMsgId());
			return result;
		} catch (Exception e) {
			log.error("[MQ事务消息发送失败] topic:{}, tag:{}", topic, tag, e);
			throw new RuntimeException("事务消息发送失败", e);
		}
	}

	/**
	 * 构建目的地 topic:tag
	 */
	private String buildDestination(String topic, String tag) {
		return tag == null || tag.isBlank() ? topic : topic + ":" + tag;
	}

}
