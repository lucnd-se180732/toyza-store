package com.toyza.config.momo;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "momo")
public class MoMoProperties {

    /** API endpoint tạo payment */
    private String endpoint;

    /** Mã đối tác MoMo */
    private String partnerCode;

    /** Access key */
    private String accessKey;

    /** Secret key dùng để ký HMAC */
    private String secretKey;

    /** URL FE redirect sau khi thanh toán */
    private String returnUrl;

    /** Webhook (IPN) MoMo gọi server */
    private String notifyUrl;

    /** Loại request (captureWallet, payWithATM, ...) */
    private String requestType = "captureWallet";
}
