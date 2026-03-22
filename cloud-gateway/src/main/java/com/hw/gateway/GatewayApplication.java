package com.hw.gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@Slf4j
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
//@EnableScheduling
public class GatewayApplication {

	public static void main(String[] args) {
		try {
			// 添加此代码，在Sentinel控制台中做判断使用
			System.setProperty("csp.sentinel.app.type", "1");
			SpringApplication.run(GatewayApplication.class, args);
			log.info("网关模块启动成功 ～(￣▽￣～)(～￣▽￣)～");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}