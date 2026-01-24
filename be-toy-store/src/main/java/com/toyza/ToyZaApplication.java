package com.toyza;

import com.toyza.security.oauth.OAuth2Properties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(OAuth2Properties.class)
@ConfigurationPropertiesScan
public class ToyZaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ToyZaApplication.class, args);
    }

}
