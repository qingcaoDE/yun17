package com.hw.system.service.mq;

import com.alibaba.fastjson2.JSON;
import com.aliyun.openservices.ons.api.Action;
import com.aliyun.openservices.ons.api.ConsumeContext;
import com.aliyun.openservices.ons.api.Message;
import com.aliyun.openservices.ons.api.MessageListener;
import com.hw.common.core.entity.common.UserRefund;
import com.hw.common.core.entity.mq.MqTag;
import com.hw.common.core.entity.mq.PayNotifyMsg;
import com.hw.common.core.entity.mq.RefundMsg;
import com.hw.common.core.entity.mq.TransferResultMsg;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class PayListener implements MessageListener {

	private static final String SUCCESS = "SUCCESS";

	@Qualifier("taskExecutor")
	@Autowired
	ThreadPoolTaskExecutor taskExecutor;

	@Override
	public Action consume(Message message, ConsumeContext consumeContext) {
		String msgBody = new String(message.getBody(), StandardCharsets.UTF_8);
		String msgType = message.getUserProperties("type");
		log.info("######## received:" + message.getTopic() + " msgBody  " + msgBody + "  message  " + message.getTag());
		if (StringUtils.equals(message.getTag(), MqTag.COMPANY_RECHARGE_RESULT.name())) {
			payOrderNotify(msgBody);
		} else if (StringUtils.equals(message.getTag(), MqTag.COMPANY_WITHDRAW_RESULT.name())) {
			withdraw(msgBody);
		} else if (StringUtils.equals(message.getTag(), MqTag.USER_REFUND_RESULT.name())) {
			taskExecutor.execute(new Runnable() {
				@Override
				public void run() {
					refund(msgBody);
				}
			});
		}
		return Action.CommitMessage;
	}

	private void refund(String msgBody) {
		log.info("refund    ########   ===============》received:" + msgBody);
		RefundMsg refundMsg = JSON.parseObject(msgBody, RefundMsg.class);
		log.info("退款mq解析：{}", refundMsg);
		if (refundMsg != null) {
			log.info("开始更新状态");
		}
	}

	private void rechargeUser(UserRefund userRefund) {
		if (userRefund.getRefundStatus() == UserRefund.REFUNDSTATUS_DEF) {
		}
	}

	private void withdraw(String msgBody) {
		TransferResultMsg transferResultMsg = JSON.parseObject(msgBody, TransferResultMsg.class);
		if (transferResultMsg != null) {
		}
	}

	private void payOrderNotify(String msgBody) {
		PayNotifyMsg payNotifyMsg = JSON.parseObject(msgBody, PayNotifyMsg.class);
		if (payNotifyMsg != null) {
		}
	}

}
