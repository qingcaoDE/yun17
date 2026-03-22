package common.mq.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionListener;
import org.apache.rocketmq.spring.core.RocketMQLocalTransactionState;
import org.springframework.messaging.Message;

/**
 * @Description 事务消息监听器抽象基类 保证本地事务和消息发送的原子性
 * @PackageName common.mq.service
 * @Classname AbstractMqTransactionListener
 * @Author hewen
 * @Date 2026/3/22 20:21
 */
@Slf4j
public abstract class AbstractMqTransactionListener implements RocketMQLocalTransactionListener {

	/**
	 * 执行本地事务（消息发送成功后触发）
	 * @param message 消息体
	 * @param arg 业务参数
	 * @return 事务状态：COMMIT/ROLLBACK/UNKNOW
	 */
	@Override
	public RocketMQLocalTransactionState executeLocalTransaction(Message message, Object arg) {
		String transactionId = message.getHeaders().getId().toString();
		log.info("[MQ事务消息] 开始执行本地事务，transactionId:{}", transactionId);
		try {
			// 执行业务本地事务
			boolean success = doLocalTransaction(message, arg);
			if (success) {
				log.info("[MQ事务消息] 本地事务执行成功，transactionId:{}", transactionId);
				return RocketMQLocalTransactionState.COMMIT;
			} else {
				log.error("[MQ事务消息] 本地事务执行失败，transactionId:{}", transactionId);
				return RocketMQLocalTransactionState.ROLLBACK;
			}
		} catch (Exception e) {
			log.error("[MQ事务消息] 本地事务执行异常，transactionId:{}", transactionId, e);
			// 异常时返回未知，等待回查
			return RocketMQLocalTransactionState.UNKNOWN;
		}
	}

	/**
	 * 事务回查（本地事务长时间未提交/回滚时触发）
	 * @param message 消息体
	 * @return 事务状态
	 */
	@Override
	public RocketMQLocalTransactionState checkLocalTransaction(Message message) {
		String transactionId = message.getHeaders().getId().toString();
		log.info("[MQ事务消息] 执行事务回查，transactionId:{}", transactionId);
		try {
			// 查询本地事务状态
			RocketMQLocalTransactionState state = checkLocalTransactionState(message);
			log.info("[MQ事务消息] 事务回查完成，transactionId:{}, state:{}", transactionId, state);
			return state;
		} catch (Exception e) {
			log.error("[MQ事务消息] 事务回查异常，transactionId:{}", transactionId, e);
			return RocketMQLocalTransactionState.UNKNOWN;
		}
	}

	/**
	 * 执行本地事务（子类实现，比如订单创建、库存扣减）
	 * @param message 消息体
	 * @param arg 业务参数
	 * @return 事务是否执行成功
	 */
	protected abstract boolean doLocalTransaction(Message message, Object arg);

	/**
	 * 检查本地事务状态（子类实现，根据订单号/事务ID查询本地事务是否执行成功）
	 * @param message 消息体
	 * @return 事务状态
	 */
	protected abstract RocketMQLocalTransactionState checkLocalTransactionState(Message message);

}
