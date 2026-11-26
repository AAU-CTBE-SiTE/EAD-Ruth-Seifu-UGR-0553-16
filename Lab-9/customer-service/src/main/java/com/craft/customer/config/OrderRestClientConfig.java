package com.craft.customer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class OrderRestClientConfig {

    @Value("${order.service.url}")
    private String orderServiceUrl;

    @Bean
    public RestClient orderServiceRestClient() {
        return RestClient.builder()
                .baseUrl(orderServiceUrl)
                .build();
    }
}
