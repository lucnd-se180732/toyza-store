package com.toyza.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.toyza.dto.request.ToyRequestDTO;
import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.service.interfaces.ToyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/toys")
@RequiredArgsConstructor
public class ToyController {

    private final ToyService toyService;

    //=============== Toy Management =================//

    @PostMapping
    @PreAuthorize("hasAuthority('PRODUCT_CREATE')")
    public ResponseEntity<ToyResponseDTO> createToy(@RequestBody ToyRequestDTO toyRequestDTO) {
        ToyResponseDTO response = toyService.createToy(toyRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    @PreAuthorize("hasAuthority('PRODUCT_LIST')")
    public ResponseEntity<Page<ToyResponseDTO>> getAllToys(@RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size,
                                                            @RequestParam(defaultValue = "name") String sortBy,
                                                            @RequestParam(defaultValue = "ASC") String direction) {
        Page<ToyResponseDTO> toys = toyService.getAllToys(page, size, sortBy, direction);
        return ResponseEntity.ok(toys);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<ToyResponseDTO> getToyById(@PathVariable String id) {
        ToyResponseDTO toy = toyService.getToyById(id);
        return ResponseEntity.ok(toy);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PRODUCT_UPDATE')")
    public ResponseEntity<ToyResponseDTO> updateToy(@PathVariable String id, @RequestBody ToyRequestDTO toyRequestDTO) {
        ToyResponseDTO response = toyService.updateToy(id, toyRequestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    public ResponseEntity<Void> deleteToy(@PathVariable String id) {
        toyService.deleteToy(id);
        return ResponseEntity.noContent().build();
    }


    //=============== Parent Toy Management =================//
    @GetMapping("/sets")
    @PreAuthorize("hasAuthority('PRODUCT_LIST')")
    public ResponseEntity<Page<ToyResponseDTO>> getToySets(@RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size,
                                                            @RequestParam(defaultValue = "name") String sortBy,
                                                            @RequestParam(defaultValue = "ASC") String direction) {
        Page<ToyResponseDTO> toySets = toyService.getToySets(page, size, sortBy, direction);
        return ResponseEntity.ok(toySets);
    }

    @PutMapping("/sets/{parentToyId}")
    @PreAuthorize("hasAuthority('PRODUCT_UPDATE')")
    public ResponseEntity<ToyResponseDTO> updateToySetChildren(@RequestBody List<String> childToyIds,
                                                               @PathVariable String parentToyId) {
        ToyResponseDTO response = toyService.updateToySetChildren(childToyIds, parentToyId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/sets/{parentToyId}")
    @PreAuthorize("hasAuthority('PRODUCT_DELETE')")
    public ResponseEntity<Void> deleteToySet(@PathVariable String parentToyId,
                                             @RequestParam(defaultValue = "0") int page,
                                            @RequestParam(defaultValue = "10") int size,
                                            @RequestParam(defaultValue = "name") String sortBy,
                                            @RequestParam(defaultValue = "ASC") String direction) {
        toyService.deleteToySet(parentToyId, page, size, sortBy, direction);
        return ResponseEntity.noContent().build();
    }

    //=============== Child Toy Management =================//
    @GetMapping("/sets/{parentToyId}/children")
    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    public ResponseEntity<Page<ToyResponseDTO>> getChildToysByParentToy(@PathVariable String parentToyId,
                                                                        @RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size,
                                                                        @RequestParam(defaultValue = "name") String sortBy,
                                                                        @RequestParam(defaultValue = "ASC") String direction) {
        Page<ToyResponseDTO> childToys = toyService.getChildToysByParentToy(parentToyId, page, size, sortBy, direction);
        return ResponseEntity.ok(childToys);
    }

    //=============== Standalone Toy Management =================//
    @GetMapping("/standalone")
    @PreAuthorize("hasAuthority('PRODUCT_LIST')")
    public ResponseEntity<Page<ToyResponseDTO>> getStandaloneToys(@RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size,
                                                                  @RequestParam(defaultValue = "name") String sortBy,
                                                                  @RequestParam(defaultValue = "ASC") String direction) {
        Page<ToyResponseDTO> standaloneToys = toyService.getStandaloneToys(page, size, sortBy, direction);
        return ResponseEntity.ok(standaloneToys);
    }

}
