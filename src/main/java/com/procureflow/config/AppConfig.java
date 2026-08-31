package com.procureflow.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

// A @Configuration class is where we manually create beans that Spring
// doesn't know how to build automatically (like RestTemplate - a third-party
// style HTTP client class, not something Spring creates by default).
@Configuration
public class AppConfig {

    // RestTemplate is what AiSummaryService uses to call the external LLM API
    // over plain HTTP, similar to how Postman sends a request.
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
