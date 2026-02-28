package com.toyza.controller;

import com.toyza.dto.request.CreateVoucherRequest;
import com.toyza.dto.request.UpdateVoucherRequest;
import com.toyza.dto.response.VoucherResponse;
import com.toyza.service.interfaces.VoucherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/vouchers")
@RequiredArgsConstructor
public class VoucherController {

    private final VoucherService voucherService;

    // ================= CREATE =================
    @PostMapping
    @PreAuthorize("hasAuthority('VOUCHER_CREATE')")
    public ResponseEntity<VoucherResponse> create(
            @Valid @RequestBody CreateVoucherRequest request
    ) {
        VoucherResponse response = voucherService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ================= UPDATE =================
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('VOUCHER_UPDATE')")
    public ResponseEntity<VoucherResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateVoucherRequest request
    ) {
        VoucherResponse response = voucherService.update(id, request);
        return ResponseEntity.ok(response);
    }

    // ================= GET BY ID =================
    @GetMapping("/{id}")
    @PreAuthorize("permitAll()")
    public ResponseEntity<VoucherResponse> getById(
            @PathVariable UUID id
    ) {
        VoucherResponse response = voucherService.getById(id);
        return ResponseEntity.ok(response);
    }

    // ================= GET ALL =================
    @GetMapping
    @PreAuthorize("permitAll()")
    public ResponseEntity<List<VoucherResponse>> getAll() {
        List<VoucherResponse> responses = voucherService.getAll();
        return ResponseEntity.ok(responses);
    }

}
