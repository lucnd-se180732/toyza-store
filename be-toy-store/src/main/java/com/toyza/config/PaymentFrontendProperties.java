package com.toyza.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "frontend.payment")
public class PaymentFrontendProperties {
    private String successUrl;
    private String cancelUrl;
}
