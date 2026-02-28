package com.toyza.controller;

import com.toyza.dto.request.ToyImageRequestDTO;
import com.toyza.dto.response.ToyImageResponseDTO;
import com.toyza.service.interfaces.ToyImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/toys/{toyId}/images")
@RequiredArgsConstructor
public class ToyImageController {

    private final ToyImageService toyImageService;

    @PostMapping
    public ResponseEntity<ToyImageResponseDTO> addToyImage(
            @PathVariable String toyId,
            @RequestBody ToyImageRequestDTO toyImageRequestDTO) {
        ToyImageResponseDTO response = toyImageService.addToyImage(toyId, toyImageRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ToyImageResponseDTO>> getToyImages(@PathVariable String toyId) {
        List<ToyImageResponseDTO> images = toyImageService.getToyImages(toyId);
        return ResponseEntity.ok(images);
    }

    @GetMapping("/primary")
    public ResponseEntity<ToyImageResponseDTO> getPrimaryImage(@PathVariable String toyId) {
        ToyImageResponseDTO image = toyImageService.getPrimaryImage(toyId);
        return ResponseEntity.ok(image);
    }

    @PutMapping("/{imageId}")
    public ResponseEntity<ToyImageResponseDTO> updateToyImage(
            @PathVariable String toyId,
            @PathVariable Long imageId,
            @RequestBody ToyImageRequestDTO toyImageRequestDTO) {
        ToyImageResponseDTO response = toyImageService.updateToyImage(imageId, toyImageRequestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{imageId}")
    public ResponseEntity<Void> deleteToyImage(
            @PathVariable String toyId,
            @PathVariable Long imageId) {
        toyImageService.deleteToyImage(imageId);
        return ResponseEntity.noContent().build();
    }
}
