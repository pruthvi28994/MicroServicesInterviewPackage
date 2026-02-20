package com.pruthvi.demo.configs;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
	
	//Not really Required u can do this at Controller level to or at configuration to
    @Bean
    OpenAPI employeeOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Employee Controller API")
                .description("API documentation for Employee Controller implementation")
                .version("v1.0"));
    }

}
