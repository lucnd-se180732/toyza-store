package com.toyza.service.interfaces;

import java.util.List;

import com.toyza.dto.request.CategoryRequestDTO;
import com.toyza.dto.response.CategoryResponseDTO;
import com.toyza.dto.response.ToyResponseDTO;

public interface CategoryService {

    CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);

    CategoryResponseDTO getCategoryById(String id);

    void deleteCategoryById(String id);

    CategoryResponseDTO updateCategory(String id, CategoryRequestDTO categoryRequestDTO);

    List<CategoryResponseDTO> getAllCategories();

}
