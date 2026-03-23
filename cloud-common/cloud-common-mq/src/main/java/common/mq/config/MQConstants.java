package common.mq.config;

/**
 * @Description 消息队列常量
 * @PackageName common.mq.config
 * @Classname MQConstants
 * @Author hewen
 * @Date 2026/3/22 15:54
 */
public class MQConstants {

	//订单创建主题
	public static final String ORDER_TOPIC = "order-topic-";

	//订单创建组
	public static final String ORDER_CONSUMER_GROUP = "order-consumer-group-";

	//订单创建标签
	public static final String ORDER_CREATE_TAG = "order-create-";

}
