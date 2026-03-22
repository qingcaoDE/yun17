package common.mq.service;



import lombok.extern.slf4j.Slf4j;

/**
 * @Description 死信队列消费抽象基类 自动监听对应消费者组的死信队列，处理消费最终失败的消息
 * @PackageName common.mq.service
 * @Classname AbstractDlqMqConsumer
 * @Author hewen
 * @Date 2026/3/22 20:19
 */
@Slf4j
public abstract class AbstractDlqMqConsumer<T> extends AbstractMqConsumer<T> {

	/**
	 * 获取死信队列对应的原消费者组
	 */
	protected abstract String getTargetConsumerGroup();

	/**
	 * 死信消息处理逻辑（子类实现，比如人工通知、落库备份、补偿处理）
	 * @param message 死信消息体
	 * @return 处理是否成功
	 */
	@Override
	protected abstract boolean doProcess(T message);

	/**
	 * 死信队列topic固定格式：%DLQ% + 原消费者组
	 */
	public String getDlqTopic() {
		return "%DLQ%" + getTargetConsumerGroup();
	}
}
