package com.toyza.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class BuyNowRequest {

    private UUID toyId;
    private Integer quantity;
    private String recipientName;
    private String phoneNumber;
    private String address;
    private String voucherCode;
}

