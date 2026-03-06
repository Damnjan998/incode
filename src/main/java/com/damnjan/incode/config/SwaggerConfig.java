package com.damnjan.incode.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

  @Bean
  public OpenAPI getOpenAPI() {

    return new OpenAPI()
        .info(new Info()
            .title("Company Verification API")
            .version("1.0.0")
            .description("API documentation for retrieving and verifying companies"));
  }
}
