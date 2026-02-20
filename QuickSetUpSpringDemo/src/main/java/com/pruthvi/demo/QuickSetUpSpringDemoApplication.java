package com.pruthvi.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAspectJAutoProxy
@EnableAsync
public class QuickSetUpSpringDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuickSetUpSpringDemoApplication.class, args);
	}

}
