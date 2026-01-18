package com.toyza.dto.request;

import lombok.Getter;

import java.util.List;

@Getter
public class OrderRequest {

    private String recipientName;
    private String phoneNumber;
    private String address;
    private String voucherCode;
    private String note;
}
