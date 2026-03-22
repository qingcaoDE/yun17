package com.hw.system.properties;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@Component
public class AliRocketProperties {

    @Value("${rocketmq.ONSAddr:#{null}}")
    private String onsAddr;

    @Value("${rocketmq.AccessKey:#{null}}")
    private String accessKey;

    @Value("${rocketmq.SecretKey:#{null}}")
    private String secretKey;

    @Value("${rocketmq.GroupId:#{null}}")
    private String groupId;

    @Value("${rocketmq.OrderGroupId:#{null}}")
    private String orderGroupId;

    @Value("${rocketmq.ConsumeThreadNums:#{null}}")
    private String consumeThreadNums;

    @Value("${rocketmq.MaxReconsumeTimes:#{null}}")
    private String maxReconsumeTimes;

    @Value("${rocketmq.SendMsgTimeoutMillis:#{null}}")
    private String sendMsgTimeoutMillis;

    @Value("${rocketmq.Topic.cmdMessage:#{null}}")
    private String cmdMessageTopic;

    @Value("${rocketmq.Topic.receiveMessage:#{null}}")
    private String receiveMessageTopic;

    @Value("${rocketmq.Topic.orderSend:#{null}}")
    private String orderTopic;

    @Value("${rocketmq.Topic.companyNotify:#{null}}")
    private String companyNotifyTopic;

    @Value("${rocketmq.Topic.orderNotify:#{null}}")
    private String orderNotifyTopic;

}
