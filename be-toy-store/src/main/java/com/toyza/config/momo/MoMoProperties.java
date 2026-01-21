package com.toyza.config.momo;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "momo")
public class MoMoProperties {

    private String endpoint;

    private String partnerCode;

    private String accessKey;

    private String secretKey;

    private String returnUrl;

    private String notifyUrl;

    private String requestType = "captureWallet";
}
