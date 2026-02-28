package com.toyza.dto.response;

import com.toyza.enums.Status;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BranchResponseDTO {

    private UUID id;
    private String name;
    private String address;
    private Status status;
}
