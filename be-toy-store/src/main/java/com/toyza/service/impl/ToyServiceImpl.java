package com.toyza.service.impl;

import java.util.List;
import java.util.UUID;

import com.toyza.exception.BusinessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.toyza.dto.request.ToyRequestDTO;
import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Toys;
import com.toyza.entity.Category;
import com.toyza.enums.Status;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.mapper.ToyMapper;
import com.toyza.repository.ToysRepository;
import com.toyza.repository.CategoryRepository;
import com.toyza.service.interfaces.ToyService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ToyServiceImpl implements ToyService {

    private final ToysRepository toysRepository;
    private final ToyMapper toyMapper;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public ToyResponseDTO createToy(ToyRequestDTO toyRequestDTO) {

        if (toysRepository.existsBySku(toyRequestDTO.getSku())) {
            throw new BusinessException("SKU already exists");
        }

        Toys toy = new Toys();
        toy.setName(toyRequestDTO.getName());
        toy.setDescription(toyRequestDTO.getDescription());
        toy.setPrice(toyRequestDTO.getPrice());
        toy.setSku(toyRequestDTO.getSku());
        toy.setStatus(Status.ACTIVE);
        if (toyRequestDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(toyRequestDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));    
            toy.setCategory(category);
        }
        Toys saved = toysRepository.save(toy);
        return toyMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public List<ToyResponseDTO> getAllToys() {
        return toysRepository.findAll().stream()
                .map(toyMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ToyResponseDTO getToyById(String toyId) {
        UUID id = UUID.fromString(toyId);
        Toys toy = toysRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Toy not found"));
        return toyMapper.toResponse(toy);
    }

    @Override
    @Transactional
    public ToyResponseDTO updateToy(String toyId, ToyRequestDTO toyRequestDTO) {
        UUID id = UUID.fromString(toyId);
        Toys existing = toysRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Toy not found"));

        if (toysRepository.existsBySkuAndIdNot(toyRequestDTO.getSku(), id)) {
            throw new BusinessException("SKU already exists");
        }

        existing.setName(toyRequestDTO.getName());
        existing.setDescription(toyRequestDTO.getDescription());
        existing.setPrice(toyRequestDTO.getPrice());
        existing.setSku(toyRequestDTO.getSku());
        // Status giữ nguyên
        if (toyRequestDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(toyRequestDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            existing.setCategory(category);
        }
        Toys saved = toysRepository.save(existing);
        return toyMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteToy(String toyId) {
        UUID id = UUID.fromString(toyId);
        if (!toysRepository.existsById(id)) {
            throw new ResourceNotFoundException("Toy not found");
        }
        toysRepository.deleteById(id);
    }

    @Override
    public List<ToyResponseDTO> getToysByCategory(String categoryId) {
        UUID catId = UUID.fromString(categoryId);
        Category category = categoryRepository.findById(catId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return toysRepository.findByCategory(category).stream()
                .map(toyMapper::toResponse)
                .toList();
    }
}