package com.toyza.service.interfaces;

import com.toyza.dto.request.ToyImageRequestDTO;
import com.toyza.dto.response.ToyImageResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ToyImageService {
    
    ToyImageResponseDTO addToyImage(String toyId, ToyImageRequestDTO toyImageRequestDTO);
    
    List<ToyImageResponseDTO> getToyImages(String toyId);
    
    ToyImageResponseDTO getPrimaryImage(String toyId);
    
    ToyImageResponseDTO updateToyImage(Long imageId, ToyImageRequestDTO toyImageRequestDTO);
    
    void deleteToyImage(Long imageId);
}
