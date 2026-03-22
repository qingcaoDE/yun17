package common.mq.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import common.mq.config.MqProperties;
import jakarta.annotation.Resource;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;

/**
 * @Description MQ消费者抽象基类，统一处理消费逻辑、重试、死信触发
 * @PackageName common.mq.service
 * @Classname AbstractMqConsumer
 * @Author hewen
 * @Date 2026/3/22 16:00
 */
@Slf4j
public abstract class AbstractMqConsumer<T> implements RocketMQListener<String> {

	@Resource
	protected ObjectMapper objectMapper;

	@Resource
	protected MqProperties mqProperties;

	/**
	 * 获取消息体的类型
	 */
	protected abstract Class<T> getMessageType();

	/**
	 * 业务消费逻辑（子类实现）
	 * @param message 消息体
	 * @return 消费是否成功
	 */
	protected abstract boolean doProcess(T message);

	/**
	 * 消费失败回调（超过最大重试次数后触发，子类可重写）
	 * @param message 原始消息
	 * @param e 异常信息
	 */
	protected void onConsumeFailed(String message, Exception e) {
		log.error("[MQ消费最终失败] 已超过最大重试次数，进入死信队列，message:{}", message, e);
	}

	public void onMessage(String message){
		// 获取消费者注解信息
		RocketMQMessageListener annotation = this.getClass().getAnnotation(RocketMQMessageListener.class);
		String topic = annotation.topic();
		String consumerGroup = annotation.consumerGroup();
		// 获取当前重试次数
		int reconsumeTimes = getReconsumeTimes();

		log.info("[MQ消费开始] consumerGroup:{}, topic:{}, 重试次数:{}, message:{}", consumerGroup, topic, reconsumeTimes, message);
		try {
			// 反序列化消息
			T payload = objectMapper.readValue(message, getMessageType());
			// 执行业务逻辑
			boolean success = doProcess(payload);
			if (!success) {
				throw new RuntimeException("业务处理失败，触发重试");
			}
			log.info("[MQ消费成功] consumerGroup:{}, topic:{}, 重试次数:{}", consumerGroup, topic, reconsumeTimes);
		} catch (Exception e) {
			// 超过最大重试次数，触发失败回调，不再重试
			if (reconsumeTimes >= mqProperties.getMaxConsumeRetryTimes()) {
				onConsumeFailed(message, e);
				return;
			}
			log.error("[MQ消费异常] consumerGroup:{}, topic:{}, 重试次数:{}", consumerGroup, topic, reconsumeTimes, e);
			// 抛出异常，触发RocketMQ重试机制
			throw new RuntimeException("业务处理失败，触发重试");
		}
	}

	/**
	 * 获取当前消息的重试次数（子类可重写）
	 */
	protected int getReconsumeTimes() {
		// 默认从RocketMQ上下文获取，这里简化处理，子类可根据实际场景重写
		return 0;
	}
}
