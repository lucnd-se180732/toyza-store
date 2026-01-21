package com.toyza.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

    @PostMapping
    public ResponseEntity<ToyResponseDTO> createToy(@RequestBody ToyRequestDTO toyRequestDTO) {
        ToyResponseDTO response = toyService.createToy(toyRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ToyResponseDTO>> getAllToys() {
        List<ToyResponseDTO> toys = toyService.getAllToys();
        return ResponseEntity.ok(toys);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToyResponseDTO> getToyById(@PathVariable String id) {
        ToyResponseDTO toy = toyService.getToyById(id);
        return ResponseEntity.ok(toy);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToyResponseDTO> updateToy(@PathVariable String id, @RequestBody ToyRequestDTO toyRequestDTO) {
        ToyResponseDTO response = toyService.updateToy(id, toyRequestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteToy(@PathVariable String id) {
        toyService.deleteToy(id);
        return ResponseEntity.noContent().build();
    }
}
