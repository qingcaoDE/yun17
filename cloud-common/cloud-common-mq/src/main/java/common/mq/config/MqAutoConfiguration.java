package common.mq.config;


import com.fasterxml.jackson.databind.ObjectMapper;
import common.mq.service.MqSendService;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Description MQ自动配置类
 * @PackageName common.mq.config
 * @Classname MqAutoConfiguration
 * @Author hewen
 * @Date 2026/3/22 16:07
 */
@Configuration
@ConditionalOnClass(RocketMQTemplate.class)
@EnableConfigurationProperties(MqProperties.class)
public class MqAutoConfiguration {

	@Bean
	@ConditionalOnMissingBean
	public MqSendService mqSendService(RocketMQTemplate rocketMQTemplate,
	                                   MqProperties mqProperties,
	                                   ObjectMapper objectMapper) {
		return new MqSendService(rocketMQTemplate, mqProperties, objectMapper);
	}

	@Bean
	@ConditionalOnMissingBean
	public ObjectMapper objectMapper() {
		return new ObjectMapper();
	}
}
