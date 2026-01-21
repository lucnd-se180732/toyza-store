package com.toyza.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class OrderRequest {

    private String recipientName;
    private String phoneNumber;
    private String address;
    private String voucherCode;
    private String note;

    private List<UUID> cartItemIds;
}

