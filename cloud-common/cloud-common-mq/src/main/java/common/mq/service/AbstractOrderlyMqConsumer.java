package common.mq.service;

import lombok.extern.slf4j.Slf4j;

/**
 * @Description 顺序消费抽象基类 保证同一队列的消息严格按顺序消费，失败后会阻塞重试，不会跳过消息
 * @PackageName common.mq.service
 * @Classname AbstractOrderlyMqConsumer
 * @Author hewen
 * @Date 2026/3/22 20:17
 */
@Slf4j
public abstract class AbstractOrderlyMqConsumer<T> extends AbstractMqConsumer<T> {

	/**
	 * 顺序消费失败是否继续重试（默认true，保证顺序不被打乱）
	 */
	@Override
	protected void onConsumeFailed(String message, Exception e) {
		log.error("[MQ顺序消费失败] 消息顺序被阻塞，message:{}", message, e);
		// 顺序消费场景下，失败后必须重试，不能直接丢弃，否则会打乱消息顺序
		super.onConsumeFailed(message, e);
	}
}
