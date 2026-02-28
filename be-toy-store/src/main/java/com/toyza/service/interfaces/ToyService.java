package com.toyza.service.interfaces;

import java.util.List;

import org.springframework.data.domain.Page;

import com.toyza.dto.request.ToyRequestDTO;
import com.toyza.dto.request.CreateToyWithImagesRequestDTO;
import com.toyza.dto.response.ToyResponseDTO;

public interface ToyService {

    //=============== Toy Management =================//

    ToyResponseDTO createToy(ToyRequestDTO toyRequestDTO);

    /**
     * Tạo toy kèm upload ảnh cùng lúc
     * @param createToyWithImagesRequestDTO DTO chứa thông tin toy và list images
     * @return ToyResponseDTO với ảnh đã được lưu
     */
    ToyResponseDTO createToyWithImages(CreateToyWithImagesRequestDTO createToyWithImagesRequestDTO);

    Page<ToyResponseDTO> getAllToys(int page, int size, String sortBy, String direction);

    Page<ToyResponseDTO> getToysByCategory(int page, int size, String sortBy, String direction, String categoryId);

    ToyResponseDTO getToyById(String toyId);

    ToyResponseDTO updateToy(String toyId, ToyRequestDTO toyRequestDTO);

    void deleteToy(String toyId); 

    //=============== Parent Toy Management =================//

    Page<ToyResponseDTO> getToySets(int page, int size, String sortBy, String direction);

    ToyResponseDTO updateToySetChildren(List<String> childToyIds, String parentToyId);

    void deleteToySet(String parentToyId, int page, int size, String sortBy, String direction);


    //=============== Child Toy Management =================//

    Page<ToyResponseDTO> getChildToysByParentToy(String parentToyId, int page, int size, String sortBy, String direction);

    //=============== Standalone Toy Management =================//

    Page<ToyResponseDTO> getStandaloneToys(int page, int size, String sortBy, String direction);

}
