package com.hw.supere.service.grc.consumer;//package com.hw.supere.service.mq.grpc.consumer;
//
//import com.alibaba.fastjson2.JSON;
//import com.hw.supere.service.mq.grpc.consumer.dto.UserMessage;
//import org.apache.rocketmq.client.annotation.RocketMQMessageListener;
//import org.apache.rocketmq.client.apis.consumer.ConsumeResult;
//import org.apache.rocketmq.client.apis.message.MessageView;
//import org.apache.rocketmq.client.core.RocketMQListener;
//import org.springframework.stereotype.Service;
//
//import java.nio.ByteBuffer;
//import java.nio.charset.StandardCharsets;
//
///**
// * @Description 普通消息消费者 - 支持多种消息类型
// * @PackageName com.hw.supere.service.mq.consumer
// * @Classname NormalConsumer
// * @Author hewen
// * @Date 2026/3/18 01:29
// */
//@Service
//@RocketMQMessageListener(endpoints = "${demo.fifo.rocketmq.endpoints:}", topic = "${demo.rocketmq.normal-topic}",
//		consumerGroup = "${demo.rocketmq.message-group}", tag = "*")
//public class NormalConsumer implements RocketMQListener {
//
//	@Override
//	public ConsumeResult consume(MessageView messageView) {
//		System.out.println("========== 收到消息 ==========");
//		System.out.println("Topic: " + messageView.getTopic());
//		System.out.println("MessageId: " + messageView.getMessageId());
//		try {
//			ByteBuffer body = messageView.getBody();
//			if (body == null || !body.hasRemaining()) {
//				System.out.println("消息体为空");
//				return ConsumeResult.FAILURE;
//			}
//
//			byte[] data = new byte[body.remaining()];
//			body.get(data);
//
//			String jsonStr = new String(data, StandardCharsets.UTF_8);
//			System.out.println("原始消息内容：" + jsonStr);
//
//			if (jsonStr.trim().isEmpty()) {
//				System.out.println("消息内容为空");
//				return ConsumeResult.FAILURE;
//			}
//			Object messageObj = parseMessage(jsonStr);
//			if (messageObj != null) {
//				if (messageObj instanceof UserMessage userMessage) {
//					System.out.println("【UserMessage 对象】ID: " + userMessage.getId() +
//							", 姓名：" + userMessage.getUserName() +
//							", 年龄：" + userMessage.getUserAge());
//				} else if (messageObj instanceof String) {
//					System.out.println("【String 类型】" + messageObj);
//				} else {
//					System.out.println("【其他类型】" + messageObj.toString());
//				}
//			} else {
//				System.out.println("无法解析消息");
//				return ConsumeResult.FAILURE;
//			}
//		} catch (Exception e) {
//			System.out.println("消息处理失败：" + e.getMessage());
//			e.printStackTrace();
//			return ConsumeResult.FAILURE;
//		}
//
//		System.out.println("============================");
//		return ConsumeResult.SUCCESS;
//	}
//
//	/**
//	 * 智能解析消息类型
//	 */
//	private Object parseMessage(String jsonStr) {
//		try {
//			if (jsonStr.startsWith("{")) {
//				if (jsonStr.contains("userName") || jsonStr.contains("userAge")) {
//					return JSON.parseObject(jsonStr, UserMessage.class);
//				}
//			}
//
//			if (!jsonStr.startsWith("{") && !jsonStr.startsWith("[")) {
//				return jsonStr;
//			}
//
//			return jsonStr;
//		} catch (Exception e) {
//			System.out.println("JSON 解析失败，返回原始字符串：" + e.getMessage());
//			return jsonStr;
//		}
//	}
//}
