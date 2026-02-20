package com.pruthvi.demo.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.pruthvi.demo.constant.MethodsAllowed;

@Configuration
public class AngularUIConfig {

	@Bean
	WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**").allowedOrigins("http://localhost:4200")
						.allowedMethods(MethodsAllowed.METHOD_GET, MethodsAllowed.METHOD_POST,
								MethodsAllowed.METHOD_PUT, MethodsAllowed.METHOD_DELETE)
						.allowCredentials(true);
			}
		};
	}

}
