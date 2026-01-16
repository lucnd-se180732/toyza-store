package com.toyza.config.momo;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
@EnableConfigurationProperties(MoMoProperties.class)
public class MoMoConfig {

    public RestTemplate momoRestTemplate() {
        return new RestTemplate();
    }
}