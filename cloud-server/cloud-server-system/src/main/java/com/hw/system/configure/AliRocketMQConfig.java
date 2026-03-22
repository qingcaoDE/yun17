package com.hw.system.configure;

import com.aliyun.openservices.ons.api.MessageListener;
import com.aliyun.openservices.ons.api.PropertyKeyConst;
import com.aliyun.openservices.ons.api.bean.ConsumerBean;
import com.aliyun.openservices.ons.api.bean.ProducerBean;
import com.aliyun.openservices.ons.api.bean.Subscription;
import com.hw.system.properties.AliRocketProperties;
import com.hw.system.service.mq.PayListener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * 阿里云rocket配置
 * @author dingshijun
 * @date 2022-06-15
 **/
@Component
@Slf4j
public class AliRocketMQConfig {


    @Resource
    private AliRocketProperties aliRocketProperties;

    @Resource
    private PayListener payListener;

    /**
     * 商户执行下发生产者
     * @return
     */
    @Bean(name = "merchantsCmdProducer", initMethod = "start", destroyMethod = "shutdown")
    public ProducerBean receiveProducer() {
        ProducerBean producerBean = new ProducerBean();
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.NAMESRV_ADDR, aliRocketProperties.getOnsAddr());
        properties.setProperty(PropertyKeyConst.AccessKey, aliRocketProperties.getAccessKey());
        properties.setProperty(PropertyKeyConst.SecretKey, aliRocketProperties.getSecretKey());
        properties.setProperty(PropertyKeyConst.GROUP_ID, aliRocketProperties.getGroupId());
        properties.setProperty(PropertyKeyConst.SendMsgTimeoutMillis, aliRocketProperties.getSendMsgTimeoutMillis());
        properties.setProperty(PropertyKeyConst.SendMsgTimeoutMillis, aliRocketProperties.getSendMsgTimeoutMillis());
        producerBean.setProperties(properties);
        return producerBean;
    }


    @Bean(name = "consumer", initMethod = "start", destroyMethod = "shutdown")
    public ConsumerBean defConsumerBean() {
        Properties properties = new Properties();
        properties.setProperty(PropertyKeyConst.AccessKey, aliRocketProperties.getAccessKey());
        properties.setProperty(PropertyKeyConst.SecretKey, aliRocketProperties.getSecretKey());
        properties.setProperty(PropertyKeyConst.NAMESRV_ADDR, aliRocketProperties.getOnsAddr());
        properties.setProperty(PropertyKeyConst.GROUP_ID, aliRocketProperties.getOrderGroupId());
        properties.setProperty(PropertyKeyConst.SuspendTimeMillis, aliRocketProperties.getSendMsgTimeoutMillis());
        // 消息消费失败时的最大重试次数
        properties.setProperty(PropertyKeyConst.MaxReconsumeTimes, aliRocketProperties.getMaxReconsumeTimes());
        properties.setProperty(PropertyKeyConst.ConsumeThreadNums, aliRocketProperties.getConsumeThreadNums());
        //properties.setProperty(PropertyKeyConst.MessageModel, PropertyValueConst.BROADCASTING);
        Map<Subscription, MessageListener> map = new HashMap<Subscription, MessageListener>();

        Subscription subscriptionPay = new Subscription();
        subscriptionPay.setTopic(aliRocketProperties.getCompanyNotifyTopic());
//        多个 ||
//        subscriptionPay.setExpression(MqTag.COMPANY_RECHARGE_RESULT.name() + "||" + MqTag.COMPANY_WITHDRAW_RESULT.name());
        subscriptionPay.setExpression("*");
        log.info(properties.getProperty(PropertyKeyConst.GROUP_ID) + "  topic " + subscriptionPay.getTopic() + " listen....  " + subscriptionPay.getExpression());
        map.put(subscriptionPay, payListener);
        log.info("producerCompany.. gid   " + properties.getProperty(PropertyKeyConst.GROUP_ID));
        ConsumerBean consumerBean = new ConsumerBean();
        consumerBean.setProperties(properties);
        consumerBean.setSubscriptionTable(map);
        return consumerBean;
    }

}
