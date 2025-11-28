package com.example.consulta_sri_ant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestClientConfig {

    @Bean
    public RestTemplate restTemplate() {
        // Cliente HTTP para consumir SRI y ANT
        return new RestTemplate();
    }
}
