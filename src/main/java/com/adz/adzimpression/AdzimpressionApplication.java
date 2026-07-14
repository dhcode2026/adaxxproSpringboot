package com.adz.adzimpression;

import com.adz.adzimpression.service.cdn.Cdn77Properties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
@EnableConfigurationProperties(Cdn77Properties.class)
public class AdzimpressionApplication {

	public static void main(String[] args) {
		SpringApplication.run(AdzimpressionApplication.class, args);
	}

}
