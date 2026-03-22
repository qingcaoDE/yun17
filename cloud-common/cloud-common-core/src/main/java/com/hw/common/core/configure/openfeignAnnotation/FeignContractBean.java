package com.hw.common.core.configure.openfeignAnnotation;

import feign.Contract;
import org.springframework.cloud.openfeign.AnnotatedParameterProcessor;
import org.springframework.cloud.openfeign.annotation.*;
import org.springframework.cloud.openfeign.support.SpringMvcContract;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @Description openfeign自定义注解加入
 * @PackageName com.hw.core.configure
 * @Classname FeignContractBean
 * @Author hewen
 * @Date 2023/7/27 17:50
 */
@Component
public class FeignContractBean {

	@Bean
	public Contract feignContract() {
		List<AnnotatedParameterProcessor> processors = new ArrayList<>();
		//自定义注解
		processors.add(new RequestJsonParameterProcessor());
		//openfeign自带注解
		processors.add(new CookieValueParameterProcessor());
		processors.add(new MatrixVariableParameterProcessor());
		processors.add(new PathVariableParameterProcessor());
		processors.add(new QueryMapParameterProcessor());
		processors.add(new RequestHeaderParameterProcessor());
		processors.add(new RequestParamParameterProcessor());
		processors.add(new RequestPartParameterProcessor());
		return new SpringMvcContract(processors);
	}

}