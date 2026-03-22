package com.hw.gateway.properties;

import org.eclipse.paho.client.mqttv3.*;
import org.eclipse.paho.client.mqttv3.persist.MemoryPersistence;

/**
 * @Description 描述
 * @PackageName com.hw.gateway.properties
 * @Classname test
 * @Author hewen
 * @Date 2024/7/9 下午5:25
 */
public class test {

	public static void main(String[] args) {
		String subTopic = "testtopic";
		String pubTopic = "testtopic";
		String content = "Hello World";
		int qos = 2;
		String broker = "tcp://139.199.3.26:1883";
		String clientId = "emqx_test";
		MemoryPersistence persistence = new MemoryPersistence();

		try {
			MqttClient client = new MqttClient(broker, clientId, persistence);

			// MQTT 连接选项
			MqttConnectOptions connOpts = new MqttConnectOptions();
			connOpts.setUserName("emqx_test");
			connOpts.setPassword("emqx_test_password".toCharArray());
			// 保留会话
			connOpts.setCleanSession(true);

			// 设置回调
			client.setCallback(new OnMessageCallback());

			// 建立连接
			System.out.println("建立连接: " + broker);
			client.connect(connOpts);

			System.out.println("Connected");
			System.out.println("发布消息: " + content);

			// 订阅
			client.subscribe(subTopic);

			// 消息发布所需参数
			MqttMessage message = new MqttMessage(content.getBytes());
			message.setQos(qos);
			client.publish(pubTopic, message);
			System.out.println("Message published");

			client.disconnect();
			System.out.println("断开连接");
			client.close();
			System.exit(0);
		} catch (MqttException me) {
			System.out.println("reason " + me.getReasonCode());
			System.out.println("msg " + me.getMessage());
			System.out.println("loc " + me.getLocalizedMessage());
			System.out.println("cause " + me.getCause());
			System.out.println("excep " + me);
			me.printStackTrace();
		}
	}

}
class OnMessageCallback implements MqttCallback {

	public void connectionLost(Throwable cause) {
		// 连接丢失后，一般在这里面进行重连
		System.out.println("连接断开，可以做重连");
	}

	public void messageArrived(String topic, MqttMessage message) throws Exception {
		// subscribe后得到的消息会执行到这里面
		System.out.println("接收消息主题:" + topic);
		System.out.println("接收消息Qos:" + message.getQos());
		System.out.println("接收消息内容:" + new String(message.getPayload()));
	}

	public void deliveryComplete(IMqttDeliveryToken token) {
		System.out.println("deliveryComplete---------" + token.isComplete());
	}

}
