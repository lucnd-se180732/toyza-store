package com.toyza.mapper;

import com.toyza.dto.request.CreateVoucherRequest;
import com.toyza.dto.request.UpdateVoucherRequest;
import com.toyza.dto.response.VoucherResponse;
import com.toyza.entity.Voucher;
import org.mapstruct.*;

@Mapper(componentModel = "spring", imports = com.toyza.enums.Status.class)
public interface VoucherMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "usedCount", constant = "0")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "status", expression = "java(Status.INACTIVE)")
    Voucher toEntity(CreateVoucherRequest request);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "code", ignore = true)
    @Mapping(target = "discountValue", ignore = true)
    @Mapping(target = "type", ignore = true)
    @Mapping(target = "usageLimit", ignore = true)
    @Mapping(target = "usagePerUser", ignore = true)
    @Mapping(target = "usedCount", ignore = true)
    @Mapping(target = "stackable", ignore = true)
    void updateEntity(UpdateVoucherRequest request, @MappingTarget Voucher voucher);

    VoucherResponse toResponse(Voucher voucher);
}
