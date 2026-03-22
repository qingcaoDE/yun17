package common.mq.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @Description MQ统一配置属性
 * @PackageName common.mq.config
 * @Classname MqProperties
 * @Author hewen
 * @Date 2026/3/22 15:54
 */
@Data
@ConfigurationProperties(prefix = "cloud.mq")
public class MqProperties {

	/**
	 * RocketMQ namesrv 地址
	 */
	private String nameSrvAddr = "192.168.122.110:9876";

	/**
	 * 生产者组
	 */
	private String producerGroup;

	/**
	 * 消息发送超时时间（毫秒）
	 */
	private int sendTimeout = 3000;

	/**
	 * 同步发送重试次数
	 */
	private int retryTimes = 2;

	// ==================== 新增：高级特性配置 ====================
	/**
	 * 延迟消息默认等级
	 * （RocketMQ 4.x 固定18个等级，1=1s 2=5s 3=10s 4=30s 5=1m 6=2m 7=3m 8=4m
	 *          9=5m 10=6m 11=7m 12=8m 13=9m 14=10m 15=20m 16=30m 17=1h 18=2h）
	 */
	private int defaultDelayLevel = 3;

	/**
	 * 事务消息最大回查次数
	 */
	private int transactionCheckMaxTimes = 5;

	/**
	 * 事务消息回查间隔（毫秒）
	 */
	private long transactionCheckInterval = 60000;

	/**
	 * 消费最大重试次数（超过后进入死信队列）
	 */
	private int maxConsumeRetryTimes = 3;

	/**
	 * 是否开启消息轨迹
	 */
	private boolean enableMessageTrace = false;
}
