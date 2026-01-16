package com.toyza.config.paypal;

import com.paypal.core.PayPalEnvironment;
import com.paypal.core.PayPalHttpClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PayPalProperties.class)
@RequiredArgsConstructor
public class PayPalConfig {

    private final PayPalProperties properties;


    @Bean(name = "paypalHttpClient")
    public PayPalHttpClient payPalClient() {
        PayPalEnvironment env = "live".equals(properties.getMode())
                ? new PayPalEnvironment.Live(properties.getClientId(), properties.getClientSecret())
                : new PayPalEnvironment.Sandbox(properties.getClientId(), properties.getClientSecret());

        return new PayPalHttpClient(env);
    }

}
