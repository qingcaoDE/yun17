package com.hw.system.service.common;

import com.alibaba.fastjson2.JSON;
import com.aliyun.openservices.ons.api.Message;
import com.hw.common.core.constants.mq.MQConstants;
import com.hw.common.core.dto.FreeOrderMsg;
import com.hw.system.properties.AliRocketProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 免单service mq消息发送
 */
@Service
public class FreeService {

    @Autowired
    private AliRocketMqSendService aliRocketMqSendService;

    @Autowired
    private AliRocketProperties aliRocketProperties;

    public void sendFreeMsg(FreeOrderMsg freeOrderMsg) {
        Message aliMessage = new Message(aliRocketProperties.getOrderNotifyTopic(), MQConstants.TAG_FREE_REQ, JSON.toJSONString(freeOrderMsg).getBytes());
        aliRocketMqSendService.asyncSend(aliMessage);
    }
}
