package com.hw.system.service.common;

import com.alibaba.fastjson2.JSON;
import com.aliyun.openservices.ons.api.*;
import com.hw.common.core.constants.mq.MQConstants;
import com.hw.common.core.entity.common.UserRefund;
import com.hw.common.core.entity.mq.RefundReqMsg;
import com.hw.system.properties.AliRocketProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.Date;
import java.util.Properties;

/**
 * 阿里云rocketmq消息发送
 *
 * @author dingshijun
 * @date 2022-06-16
 **/
@Service
@Slf4j
public class AliRocketMqSendService {

	@Resource
	private Producer producer;

	@Autowired
	private AliRocketProperties aliRocketProperties;

	/**
	 * 异步发送消息
	 *
	 * @param
	 */
	public void asyncSend(Message message) {
		producer.sendAsync(message, new SendCallback() {
			@Override
			public void onSuccess(SendResult var1) {
				log.info("发送topic为:" + var1.getTopic() + "  tag  " + message.getTag() + "  ,msgId为:" + var1.getMessageId() + "的消息,发送成功!");
			}

			@Override
			public void onException(OnExceptionContext onExceptionContext) {
				log.error("发送topic为:" + onExceptionContext.getTopic() + ",msgId为:" + onExceptionContext.getMessageId() + "的消息,发送异常!");
			}
		});
	}

	public void asyncRefundSend(UserRefund userRefund) {
		RefundReqMsg refundReqMsg = new RefundReqMsg();
		refundReqMsg.setRefundNo(userRefund.getRefundNo());
		refundReqMsg.setTradeNo(userRefund.getTradeNo());
		refundReqMsg.setRefundMoney(userRefund.getRefundMoney());
		refundReqMsg.setPayType(userRefund.getPayType());
		if (userRefund.getItemType() == UserRefund.ITEM_DEPOSIT) {
			refundReqMsg.setRefundReason("退押金");
		} else if (userRefund.getItemType() == UserRefund.ITEM_INSTALMENT) {
			refundReqMsg.setRefundReason("退租金");
		} else {
			refundReqMsg.setRefundReason("退款");
		}
		refundReqMsg.setItemType(userRefund.getItemType());
		Message message = new Message(aliRocketProperties.getOrderTopic(), MQConstants.TAG_USER_REFUND_REQ,
				userRefund.getRefundNo(), JSON.toJSONBytes(refundReqMsg));
		Properties properties = new Properties();
		properties.setProperty("type", MQConstants.TAG_USER_REFUND_REQ);
		message.setUserProperties(properties);
		log.info(" userRefund MSG  " + JSON.toJSONBytes(refundReqMsg));
		producer.sendAsync(message, new SendCallback() {
			@Override
			public void onSuccess(SendResult var1) {
				log.info("发送topic为:" + var1.getTopic() + "  tag  " + message.getTag() + "  ,msgId为:" + var1.getMessageId() + "的消息,发送成功!");
				userRefund.setSendStatus(UserRefund.SENDSTATUS_SUCCESS);
				userRefund.setUpdateTime(new Date());
			}

			@Override
			public void onException(OnExceptionContext onExceptionContext) {
				log.error("发送topic为:" + onExceptionContext.getTopic() + ",msgId为:" + onExceptionContext.getMessageId() + "的消息,发送异常!");
				userRefund.setSendStatus(UserRefund.SENDSTATUS_FAIL);
				userRefund.setUpdateTime(new Date());
			}
		});
	}

}
