package com.hw.supere.controller.mq.grpc;//package com.hw.supere.controller.common.mq.grpc;
//
//import com.hw.common.core.web.entity.Response;
//import com.hw.supere.service.mq.grpc.consumer.dto.UserMessage;
//import jakarta.annotation.Resource;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.rocketmq.client.annotation.RocketMQTransactionListener;
//import org.apache.rocketmq.client.apis.ClientException;
//import org.apache.rocketmq.client.apis.message.MessageId;
//import org.apache.rocketmq.client.apis.message.MessageView;
//import org.apache.rocketmq.client.apis.producer.SendReceipt;
//import org.apache.rocketmq.client.apis.producer.Transaction;
//import org.apache.rocketmq.client.apis.producer.TransactionResolution;
//import org.apache.rocketmq.client.common.Pair;
//import org.apache.rocketmq.client.core.RocketMQClientTemplate;
//import org.apache.rocketmq.client.core.RocketMQTransactionChecker;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.messaging.Message;
//import org.springframework.messaging.support.MessageBuilder;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.io.IOException;
//import java.nio.charset.StandardCharsets;
//import java.time.Duration;
//import java.util.List;
//import java.util.Map;
//import java.util.Objects;
//import java.util.concurrent.CompletableFuture;
//import java.util.concurrent.ExecutorService;
//import java.util.concurrent.Executors;
//import java.util.stream.Collectors;
//
///**
// * @Description 描述
// * @PackageName com.hw.supere.controller.common
// * @Classname MessageController
// * @Author hewen
// * @Date 2026/3/14 19:21
// */
//@RestController
//@Slf4j
//@RequestMapping("/message")
//public class GrpcMessageController {
//
//	@Resource
//	private RocketMQClientTemplate rocketMQClientTemplate;
//
//	@Value("${demo.rocketmq.fifo-topic}")
//	private String fifoTopic;
//
//	@Value("${demo.rocketmq.normal-topic}")
//	private String normalTopic;
//
//	@Value("${demo.rocketmq.delay-topic}")
//	private String delayTopic;
//
//	@Value("${demo.rocketmq.trans-topic}")
//	private String transTopic;
//
//	@Value("${demo.rocketmq.message-group}")
//	private String messageGroup;
//
//	@PostMapping("/testAsyncSendMessage")
//	public Response testAsyncSendMessage() {
//		CompletableFuture<SendReceipt> future0 = new CompletableFuture<>();
//		CompletableFuture<SendReceipt> future1 = new CompletableFuture<>();
//		CompletableFuture<SendReceipt> future2 = new CompletableFuture<>();
//		ExecutorService sendCallbackExecutor = Executors.newCachedThreadPool();
//		future0.whenCompleteAsync((sendReceipt, throwable) -> {
//			if (null != throwable) {
//				log.error("Failed to send message", throwable);
//				return;
//			}
//			log.info("Send message successfully, messageId={}", sendReceipt.getMessageId());
//		}, sendCallbackExecutor);
//		future1.whenCompleteAsync((sendReceipt, throwable) -> {
//			if (null != throwable) {
//				log.error("Failed to send message", throwable);
//				return;
//			}
//			log.info("Send message successfully, messageId={}", sendReceipt.getMessageId());
//		}, sendCallbackExecutor);
//
//		future2.whenCompleteAsync((sendReceipt, throwable) -> {
//			if (null != throwable) {
//				log.error("Failed to send message", throwable);
//				return;
//			}
//			log.info("Send message successfully, messageId={}", sendReceipt.getMessageId());
//		}, sendCallbackExecutor);
//		UserMessage userMessage = new UserMessage();
//		userMessage.setId(1);
//		userMessage.setUserName("name");
//		userMessage.setUserAge((byte) 3);
//		CompletableFuture<SendReceipt> completableFuture0 = rocketMQClientTemplate.asyncSendNormalMessage(normalTopic, userMessage, future0);
//		System.out.printf("normalSend to topic %s sendReceipt=%s %n", normalTopic, completableFuture0);
//
//		CompletableFuture<SendReceipt> completableFuture1 = rocketMQClientTemplate.asyncSendFifoMessage(fifoTopic, "fifo message",
//				messageGroup, future1);
//		System.out.printf("fifoSend to topic %s sendReceipt=%s %n", fifoTopic, completableFuture1);
//
//		CompletableFuture<SendReceipt> completableFuture2 = rocketMQClientTemplate.asyncSendDelayMessage(delayTopic,
//				"delay message".getBytes(StandardCharsets.UTF_8), Duration.ofSeconds(10), future2);
//		System.out.printf("delaySend to topic %s sendReceipt=%s %n", delayTopic, completableFuture2);
//		return Response.success();
//	}
//
//	@PostMapping("/testSendDelayMessage")
//	public Response testSendDelayMessage() {
//		UserMessage userMessage = new UserMessage();
//		userMessage.setId(1);
//		userMessage.setUserName("name");
//		userMessage.setUserAge((byte) 3);
//		SendReceipt sendReceipt = rocketMQClientTemplate.syncSendDelayMessage(delayTopic, userMessage, Duration.ofSeconds(10));
//		System.out.printf("delaySend to topic %s sendReceipt=%s %n", delayTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendDelayMessage(delayTopic, MessageBuilder.
//				withPayload("test message".getBytes()).build(), Duration.ofSeconds(30));
//		System.out.printf("delaySend to topic %s sendReceipt=%s %n", delayTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendDelayMessage(delayTopic, "this is my message",
//				Duration.ofSeconds(60));
//		System.out.printf("delaySend to topic %s sendReceipt=%s %n", delayTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendDelayMessage(delayTopic, "byte messages".getBytes(StandardCharsets.UTF_8),
//				Duration.ofSeconds(90));
//		System.out.printf("delaySend to topic %s sendReceipt=%s %n", delayTopic, sendReceipt);
//		return Response.success();
//	}
//
//	@PostMapping("/testSendFIFOMessage")
//	public Response testSendFIFOMessage() {
//		UserMessage userMessage = new UserMessage();
//		userMessage.setId(1);
//		userMessage.setUserName("name");
//		userMessage.setUserAge((byte) 3);
//		SendReceipt sendReceipt = rocketMQClientTemplate.syncSendNormalMessage(normalTopic, userMessage);
//		System.out.printf("fifoSend to topic %s sendReceipt=%s %n", fifoTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendFifoMessage(fifoTopic, MessageBuilder.
//				withPayload("test message".getBytes()).build(), messageGroup);
//		System.out.printf("fifoSend to topic %s sendReceipt=%s %n", fifoTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendFifoMessage(fifoTopic, "fifo message", messageGroup);
//		System.out.printf("fifoSend to topic %s sendReceipt=%s %n", fifoTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendFifoMessage(fifoTopic, "byte message".getBytes(StandardCharsets.UTF_8), messageGroup);
//		System.out.printf("fifoSend to topic %s sendReceipt=%s %n", fifoTopic, sendReceipt);
//		return Response.success();
//	}
//
//	@PostMapping("/testSendNormalMessage")
//	public Response testSendNormalMessage() {
//		UserMessage userMessage = new UserMessage();
//		userMessage.setId(1);
//		userMessage.setUserName("name");
//		userMessage.setUserAge((byte) 3);
//		SendReceipt sendReceipt = rocketMQClientTemplate.syncSendNormalMessage(normalTopic, userMessage);
//		System.out.printf("normalSend to topic %s sendReceipt=%s %n", normalTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendNormalMessage(normalTopic, "normal message");
//		System.out.printf("normalSend to topic %s sendReceipt=%s %n", normalTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendNormalMessage(normalTopic, "byte message".getBytes(StandardCharsets.UTF_8));
//		System.out.printf("normalSend to topic %s sendReceipt=%s %n", normalTopic, sendReceipt);
//
//		sendReceipt = rocketMQClientTemplate.syncSendNormalMessage(normalTopic, MessageBuilder.
//				withPayload("test message".getBytes()).build());
//		System.out.printf("normalSend to topic %s sendReceipt=%s %n", normalTopic, sendReceipt);
//		return Response.success();
//	}
//
//	@PostMapping("/testSendTransactionMessage")
//	public Response testSendTransactionMessage() throws ClientException {
//		Pair<SendReceipt, Transaction> pair;
//		SendReceipt sendReceipt;
//		try {
//			UserMessage userMessage = new UserMessage();
//			userMessage.setId(1);
//			userMessage.setUserName("name");
//			userMessage.setUserAge((byte) 3);
//			pair = rocketMQClientTemplate.sendMessageInTransaction(transTopic, MessageBuilder.
//					withPayload(userMessage).setHeader("OrderId", 1).build());
//		} catch (ClientException e) {
//			throw new RuntimeException(e);
//		}
//		sendReceipt = pair.getSendReceipt();
//		System.out.printf("transactionSend to topic %s sendReceipt=%s %n", transTopic, sendReceipt);
//		Transaction transaction = pair.getTransaction();
//		// executed local transaction
//		if (doLocalTransaction(1)) {
//			transaction.commit();
//		} else {
//			transaction.rollback();
//		}
//		return Response.success();
//	}
//
//	@RocketMQTransactionListener
//	static class TransactionListenerImpl implements RocketMQTransactionChecker {
//		@Override
//		public TransactionResolution check(MessageView messageView) {
//			if (Objects.nonNull(messageView.getProperties().get("OrderId"))) {
//				log.info("Receive transactional message check, message={}", messageView);
//				return TransactionResolution.COMMIT;
//			}
//			log.info("rollback transaction");
//			return TransactionResolution.ROLLBACK;
//		}
//	}
//
//	boolean doLocalTransaction(int number) {
//		log.info("execute local transaction");
//		return number > 0;
//	}
//
//	public void run() throws ClientException {
//		log.info("Starting to send SQL92 test messages...");
//
//		// Send VIP high-value orders (will be matched by SQL92 filter)
//		sendVipOrder(1L, 600.0, "Beijing");
//		sendVipOrder(2L, 800.0, "Shanghai");
//
//		// Send normal orders (will not be matched by SQL92 filter)
//		sendNormalOrder(3L, 200.0, "Guangzhou");
//		sendNormalOrder(4L, 300.0, "Shenzhen");
//
//		// Send VIP low-value orders (will not be matched by SQL92 filter)
//		sendVipOrder(5L, 100.0, "Hangzhou");
//
//		log.info("All messages have been sent");
//	}
//
//	/**
//	 * Send VIP order
//	 */
//	private void sendVipOrder(Long orderId, Double amount, String region) throws ClientException {
//		Order order = new Order();
//		order.setId(orderId);
//		order.setAmount(amount);
//		order.setType("vip");
//		order.setRegion(region);
//
//		Message<?> message = MessageBuilder.withPayload(order)
//				.setHeader("type", "vip")
//				.setHeader("amount", amount)
//				.setHeader("region", region)
//				.build();
//
//		rocketMQClientTemplate.syncSendNormalMessage("orderTopic", message);
//		log.info("VIP order sent - ID: {}, Amount: {}, Region: {}", orderId, amount, region);
//	}
//
//	/**
//	 * Send normal order
//	 */
//	private void sendNormalOrder(Long orderId, Double amount, String region) throws ClientException {
//		Order order = new Order();
//		order.setId(orderId);
//		order.setAmount(amount);
//		order.setType("normal");
//		order.setRegion(region);
//
//		Message<?> message = MessageBuilder.withPayload(order)
//				.setHeader("type", "normal")
//				.setHeader("amount", amount)
//				.setHeader("region", region)
//				.build();
//
//		rocketMQClientTemplate.syncSendNormalMessage("orderTopic", message);
//		log.info("Normal order sent - ID: {}, Amount: {}, Region: {}", orderId, amount, region);
//	}
//
//	/**
//	 * Order entity class
//	 */
//	public static class Order {
//		private Long id;
//		private Double amount;
//		private String type;
//		private String region;
//
//		public Long getId() {
//			return id;
//		}
//
//		public void setId(Long id) {
//			this.id = id;
//		}
//
//		public Double getAmount() {
//			return amount;
//		}
//
//		public void setAmount(Double amount) {
//			this.amount = amount;
//		}
//
//		public String getType() {
//			return type;
//		}
//
//		public void setType(String type) {
//			this.type = type;
//		}
//
//		public String getRegion() {
//			return region;
//		}
//
//		public void setRegion(String region) {
//			this.region = region;
//		}
//
//		@Override
//		public String toString() {
//			return "Order{" +
//					"id=" + id +
//					", amount=" + amount +
//					", type='" + type + '\'' +
//					", region='" + region + '\'' +
//					'}';
//		}
//	}
//
//
//	@Resource(name = "extRocketMQTemplate")
//	RocketMQClientTemplate extRocketMQTemplate;
//
//	public void receiveSimpleConsumerMessage() throws ClientException {
//		do {
//			final List<MessageView> messages = rocketMQClientTemplate.receive(16, Duration.ofSeconds(15));
//			log.info("Received {} message(s)", messages.size());
//			for (MessageView message : messages) {
//				log.info("receive message, topic:" + message.getTopic() + " messageId:" + message.getMessageId());
//				final MessageId messageId = message.getMessageId();
//				try {
//					rocketMQClientTemplate.ack(message);
//					log.info("Message is acknowledged successfully, messageId={}", messageId);
//				} catch (Throwable t) {
//					log.error("Message is failed to be acknowledged, messageId={}", messageId, t);
//				}
//			}
//		} while (true);
//	}
//
//	public void receiveExtSimpleConsumerMessage() throws ClientException {
//		do {
//			final List<MessageView> messages = extRocketMQTemplate.receive(16, Duration.ofSeconds(15));
//			log.info("Received {} message(s)", messages.size());
//			for (MessageView message : messages) {
//				log.info("receive message, topic:" + message.getTopic() + " messageId:" + message.getMessageId());
//				final MessageId messageId = message.getMessageId();
//				try {
//					rocketMQClientTemplate.ack(message);
//					log.info("Message is acknowledged successfully, messageId={}", messageId);
//				} catch (Throwable t) {
//					log.error("Message is failed to be acknowledged, messageId={}", messageId, t);
//				}
//			}
//		} while (true);
//	}
//
//
//	public void receiveSimpleConsumerMessageAsynchronously() {
//		do {
//			int maxMessageNum = 16;
//			// Set message invisible duration after it is received.
//			Duration invisibleDuration = Duration.ofSeconds(15);
//			// Set individual thread pool for receive callback.
//			ExecutorService receiveCallbackExecutor = Executors.newCachedThreadPool();
//			// Set individual thread pool for ack callback.
//			ExecutorService ackCallbackExecutor = Executors.newCachedThreadPool();
//			CompletableFuture<List<MessageView>> future0;
//			try {
//				future0 = rocketMQClientTemplate.receiveAsync(maxMessageNum, invisibleDuration);
//			} catch (ClientException | IOException e) {
//				throw new RuntimeException(e);
//			}
//			future0.whenCompleteAsync(((messages, throwable) -> {
//				if (null != throwable) {
//					log.error("Failed to receive message from remote", throwable);
//					// Return early.
//					return;
//				}
//				log.info("Received {} message(s)", messages.size());
//				// Using messageView as key rather than message id because message id may be duplicated.
//				final Map<MessageView, CompletableFuture<Void>> map =
//						messages.stream().collect(Collectors.toMap(message -> message, rocketMQClientTemplate::ackAsync));
//				for (Map.Entry<MessageView, CompletableFuture<Void>> entry : map.entrySet()) {
//					final MessageId messageId = entry.getKey().getMessageId();
//					final CompletableFuture<Void> future = entry.getValue();
//					future.whenCompleteAsync((v, t) -> {
//						if (null != t) {
//							log.error("Message is failed to be acknowledged, messageId={}", messageId, t);
//							// Return early.
//							return;
//						}
//						log.info("Message is acknowledged successfully, messageId={}", messageId);
//					}, ackCallbackExecutor);
//				}
//
//			}), receiveCallbackExecutor);
//		} while (true);
//	}
//}
