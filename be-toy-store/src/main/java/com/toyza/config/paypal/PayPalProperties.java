package com.toyza.config.paypal;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.math.BigDecimal;

@ConfigurationProperties(prefix = "paypal")
@Getter
@Setter
public class PayPalProperties {

    private String clientId;

    private String clientSecret;

    private String mode;

    private String returnUrl;

    private String cancelUrl;

    private BigDecimal rateVndUsd;
}

