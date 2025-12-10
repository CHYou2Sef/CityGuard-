package com.cityguard.graphql.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * WebClient Configuration
 * 
 * Configures WebClient for making HTTP requests to other services.
 * WebClient is the modern, reactive HTTP client in Spring.
 * 
 * Why WebClient?
 * - Non-blocking (reactive)
 * - Better performance than RestTemplate
 * - Supports both sync and async calls
 */
@Configuration
public class WebClientConfig {

    /**
     * Create WebClient.Builder bean
     * 
     * Using Builder allows us to customize each request
     * while sharing common configuration
     */
    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
