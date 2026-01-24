package com.toyza.dto.request;


import com.toyza.enums.Status;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UpdateVoucherRequest {

    private String name;

    private String description;

    private LocalDateTime endDate;

    private Status status;
}