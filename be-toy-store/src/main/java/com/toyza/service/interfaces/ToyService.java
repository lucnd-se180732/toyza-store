package com.toyza.service.interfaces;

import java.util.List;

import com.toyza.dto.request.ToyRequestDTO;
import com.toyza.dto.response.ToyResponseDTO;

public interface ToyService {

    ToyResponseDTO createToy(ToyRequestDTO toyRequestDTO);

    List<ToyResponseDTO> getAllToys();

    List<ToyResponseDTO> getToysByCategory(String categoryId);

    ToyResponseDTO getToyById(String toyId);

    ToyResponseDTO updateToy(String toyId, ToyRequestDTO toyRequestDTO);

    void deleteToy(String toyId);  

}
