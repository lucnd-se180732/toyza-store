package com.toyza.security.oauth;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;


@Getter
@Setter
@ConfigurationProperties(prefix = "frontend.oauth2")
public class OAuth2Properties {
    private String successUrl;
}