package com.toyza.service.impl;

import org.springframework.stereotype.Service;

import com.toyza.dto.request.CategoryRequestDTO;
import com.toyza.dto.response.CategoryResponseDTO;
import com.toyza.entity.Category;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.repository.CategoryRepository;
import com.toyza.service.interfaces.CategoryService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        Category category = Category.builder()
                .name(categoryRequestDTO.getName())
                .build();
        Category saved = categoryRepository.save(category);
        return CategoryResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .build();
    }

    @Override
    public CategoryResponseDTO getCategoryById(String id) {
        UUID uuid = UUID.fromString(id);
        Category category = categoryRepository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .build();
    }

    @Override
    public void deleteCategoryById(String id) {
        UUID uuid = UUID.fromString(id);
        Category category = categoryRepository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    @Override
    public CategoryResponseDTO updateCategory(String id, CategoryRequestDTO categoryRequestDTO) {
        UUID uuid = UUID.fromString(id);
        Category category = categoryRepository.findById(uuid)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        category.setName(categoryRequestDTO.getName());
        Category saved = categoryRepository.save(category);
        return CategoryResponseDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .build();
    }

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        return categories.stream()
                .map(category -> CategoryResponseDTO.builder()
                        .id(category.getId())
                        .name(category.getName())
                        .build())
                .toList();
    }

}
