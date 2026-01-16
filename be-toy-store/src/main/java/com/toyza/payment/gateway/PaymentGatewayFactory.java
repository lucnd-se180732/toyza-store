package com.toyza.payment.gateway;

import com.toyza.enums.PaymentProvider;
import com.toyza.exception.PaymentException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PaymentGatewayFactory {

    private final Map<PaymentProvider, PaymentGateway> gatewayMap;

    public PaymentGatewayFactory(List<PaymentGateway> gateways) {
        this.gatewayMap = gateways.stream()
                .collect(Collectors.toMap(
                        PaymentGateway::getProvider,
                        g -> g
                ));
    }

    public PaymentGateway get(PaymentProvider provider) {
        PaymentGateway gateway = gatewayMap.get(provider);
        if (gateway == null) {
            throw new PaymentException("Unsupported payment provider: " + provider);
        }
        return gateway;
    }
}
