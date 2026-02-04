package com.toyza.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import com.toyza.exception.BusinessException;
import com.toyza.exception.ToyNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.toyza.dto.request.ToyRequestDTO;
import com.toyza.dto.request.CreateToyWithImagesRequestDTO;
import com.toyza.dto.response.ToyResponseDTO;
import com.toyza.entity.Toys;
import com.toyza.entity.ToyImage;
import com.toyza.entity.Category;
import com.toyza.enums.Status;
import com.toyza.exception.ResourceNotFoundException;
import com.toyza.exception.ToyImageConflictException;
import com.toyza.mapper.ToyMapper;
import com.toyza.mapper.ToyImageMapper;
import com.toyza.repository.ToysRepository;
import com.toyza.repository.CategoryRepository;
import com.toyza.repository.ToyImageRepository;
import com.toyza.service.CloudinaryService;
import com.toyza.service.interfaces.ToyService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ToyServiceImpl implements ToyService {

    private final ToysRepository toysRepository;
    private final ToyMapper toyMapper;
    private final ToyImageMapper toyImageMapper;
    private final CategoryRepository categoryRepository;
    private final CloudinaryService cloudinaryService;
    private final ToyImageRepository toyImageRepository;

    //=============== Toy Management =================//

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

        if(toyRequestDTO.getParentToyId() != null) {
            Toys parentToy = toysRepository.findById(toyRequestDTO.getParentToyId())
                    .orElseThrow(() -> new ToyNotFoundException(toyRequestDTO.getParentToyId().toString()));
            toy.setParentToy(parentToy);
            parentToy.addChild(toy);
        }

        // Handle toy images
        if (toyRequestDTO.getToyImages() != null && !toyRequestDTO.getToyImages().isEmpty()) {
            List<ToyImage> toyImages = toyRequestDTO.getToyImages().stream()
                    .map(toyImageMapper::toEntity)
                    .peek(img -> img.setToy(toy))
                    .collect(Collectors.toList());
            toy.setToyImages(toyImages);
        }

        Toys saved = toysRepository.save(toy);
        return toyMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public ToyResponseDTO createToyWithImages(CreateToyWithImagesRequestDTO createToyWithImagesRequestDTO) {
        if (toysRepository.existsBySku(createToyWithImagesRequestDTO.getSku())) {
            throw new BusinessException("SKU already exists");
        }

        // Tạo toy entity
        Toys toy = new Toys();
        toy.setName(createToyWithImagesRequestDTO.getName());
        toy.setDescription(createToyWithImagesRequestDTO.getDescription());
        toy.setPrice(createToyWithImagesRequestDTO.getPrice());
        toy.setSku(createToyWithImagesRequestDTO.getSku());
        toy.setStatus(Status.ACTIVE);

        // Set category nếu có
        if (createToyWithImagesRequestDTO.getCategoryId() != null) {
            Category category = categoryRepository.findById(createToyWithImagesRequestDTO.getCategoryId())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
            toy.setCategory(category);
        }

        // Set parent toy nếu có
        if (createToyWithImagesRequestDTO.getParentToyId() != null) {
            Toys parentToy = toysRepository.findById(createToyWithImagesRequestDTO.getParentToyId())
                    .orElseThrow(() -> new ToyNotFoundException(createToyWithImagesRequestDTO.getParentToyId().toString()));
            toy.setParentToy(parentToy);
            parentToy.addChild(toy);
        }

        // Lưu toy trước để có ID
        Toys savedToy = toysRepository.save(toy);

        // Upload ảnh và liên kết với toy
        if (createToyWithImagesRequestDTO.getImages() != null && !createToyWithImagesRequestDTO.getImages().isEmpty()) {
            List<ToyImage> toyImages = new java.util.ArrayList<>();
            Integer primaryImageIndex = createToyWithImagesRequestDTO.getPrimaryImageIndex();

            for (int i = 0; i < createToyWithImagesRequestDTO.getImages().size(); i++) {
                MultipartFile imageFile = createToyWithImagesRequestDTO.getImages().get(i);

                if (imageFile != null && !imageFile.isEmpty()) {
                    try {
                        // Upload ảnh lên Cloudinary
                        String imageUrl = cloudinaryService.uploadImage(imageFile);

                        // Tạo ToyImage entity
                        ToyImage toyImage = new ToyImage();
                        toyImage.setImageUrl(imageUrl);

                        // Đặt ảnh chính dựa trên primaryImageIndex
                        boolean isPrimary = (primaryImageIndex != null && primaryImageIndex == i);
                        toyImage.setIsPrimary(isPrimary);

                        // Kiểm tra nếu đây là ảnh chính, đảm bảo không có ảnh chính nào khác
                        if (isPrimary && toyImageRepository.existsByToyIdAndIsPrimaryTrue(savedToy.getId())) {
                            throw ToyImageConflictException.primaryImageAlreadyExists(savedToy.getId().toString());
                        }

                        toyImage.setToy(savedToy);
                        toyImages.add(toyImage);
                    } catch (Exception e) {
                        throw new BusinessException("Failed to upload image: " + e.getMessage());
                    }
                }
            }

            // Lưu tất cả toy images
            if (!toyImages.isEmpty()) {
                savedToy.setToyImages(toyImages);
                toysRepository.save(savedToy);
            }
        }

        return toyMapper.toResponse(savedToy);
    }

    @Override
    public Page<ToyResponseDTO> getAllToys(int page, int size, String sortBy, String direction) {
        // Validate page and size
        if (page < 0) {
            throw new IllegalArgumentException("Page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        // Create sort
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                sortBy
        );

        // Create pageable
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Toys> toysPage = toysRepository.findAll(pageable);

        return toysPage.map(toyMapper::toResponse);
    }

    @Override
    public ToyResponseDTO getToyById(String toyId) {
        try {
            UUID id = UUID.fromString(toyId);
            Optional<Toys> toy = toysRepository.findToyById(id);
            if (toy.isEmpty()) {    
                throw new ToyNotFoundException(toyId);
            } 
            return toyMapper.toResponse(toy.get());
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    @Transactional
    public ToyResponseDTO updateToy(String toyId, ToyRequestDTO toyRequestDTO) {
        try {
            UUID id = UUID.fromString(toyId);
            Toys existing = toysRepository.findById(id)
                    .orElseThrow(() -> new ToyNotFoundException(toyId));

            if (toysRepository.existsBySkuAndIdNot(toyRequestDTO.getSku(), id)) {
                throw new BusinessException("SKU already exists");
            }

            existing.setName(toyRequestDTO.getName());
            existing.setDescription(toyRequestDTO.getDescription());
            existing.setPrice(toyRequestDTO.getPrice());
            existing.setSku(toyRequestDTO.getSku());

            if (toyRequestDTO.getStatus() != null) {
                existing.setStatus(Status.valueOf(toyRequestDTO.getStatus()));
            }
            
            // Update category if provided
            if (toyRequestDTO.getCategoryId() != null) {
                Category category = categoryRepository.findById(toyRequestDTO.getCategoryId())
                        .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
                existing.setCategory(category);
            }

            // Check if parent toy is provided
            if (toyRequestDTO.getParentToyId() != null) {

                // Validate that the toy is not being set as its own parent
                if(existing.getChildToys() != null && !existing.getChildToys().isEmpty()) {
                    throw new BusinessException("This toy is a parent toy and cannot be assigned a parent toy");
                }

                Toys parentToy = toysRepository.findById(toyRequestDTO.getParentToyId())
                        .orElseThrow(() -> new ToyNotFoundException(toyRequestDTO.getParentToyId().toString()));
                
                // Delete from old parent if exists
                if (existing.getParentToy() != null) {
                    existing.getParentToy().removeChild(existing);
                }

                // Set new parent toy
                existing.setParentToy(parentToy);
                parentToy.addChild(existing);
            } else {
                existing.setParentToy(null);
            }

            // Update toy images if provided
            if (toyRequestDTO.getToyImages() != null) {
                // Clear existing images
                if (existing.getToyImages() != null) {
                    existing.getToyImages().clear();
                }
                
                // Add new images
                List<ToyImage> toyImages = toyRequestDTO.getToyImages().stream()
                        .map(toyImageMapper::toEntity)
                        .peek(img -> img.setToy(existing))
                        .collect(Collectors.toList());
                existing.setToyImages(toyImages);
            }

            Toys saved = toysRepository.save(existing);
            return toyMapper.toResponse(saved);
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    @Transactional
    public void deleteToy(String toyId) {
        try {
            UUID id = UUID.fromString(toyId);
            if (!toysRepository.existsById(id)) {
                throw new ToyNotFoundException(toyId);
            }

            //Check if toy is a parent toy
            Toys toy = toysRepository.findById(id).get();
            if (toy.getChildToys() != null && !toy.getChildToys().isEmpty()) {
                // Set parent toy to INACTIVE instead of deleting
                toy.setStatus(Status.INACTIVE);
            } else {  // Check if toy is a child toy or standalone toy
                // If it has a parent toy, remove from parent's child list
                if (toy.getParentToy() != null) {
                    Toys parentToy = toy.getParentToy();
                    parentToy.removeChild(toy);
                }

                // Set toy to INACTIVE instead of deleting
                toy.setStatus(Status.INACTIVE);
            }

            toysRepository.save(toy);
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    public Page<ToyResponseDTO> getToysByCategory(int page, int size, String sortBy, String direction, String categoryId) {
        // Validate page and size
        if (page < 0) {
            throw new IllegalArgumentException("Page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        // Create sort
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                sortBy
        );

        // Fetch category
        Category category = categoryRepository.findById(UUID.fromString(categoryId))
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        // Fetch toys by category
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Toys> toysPage = toysRepository.findByCategory(category, pageable);
        return toysPage.map(toyMapper::toResponse);

    }


    //=============== Parent Toy Management =================//

    @Override
    public Page<ToyResponseDTO> getToySets(int page, int size, String sortBy, String direction) {
        // Validate page and size
        if (page < 0) {
            throw new IllegalArgumentException("Page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        // Create sort
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                sortBy
        );

        // Create pageable
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Toys> toysPage = toysRepository.findToySets(pageable);

        return toysPage.map(toyMapper::toResponse);
    }

    @Override
    @Transactional
    public ToyResponseDTO updateToySetChildren(List<String> childToyIds, String parentToyId) {
        // find parent toy
        UUID parentId = UUID.fromString(parentToyId);
        Toys parentToy = toysRepository.findById(parentId)
                .orElseThrow(() -> new ResourceNotFoundException("Parent toy not found"));

        //check if is not parent toy
        if (parentToy.getParentToy() != null) {
            throw new BusinessException("The specified toy is not a parent toy");
        }
        
        //get new child toys
        Set<UUID> newChildIds = childToyIds.stream()
            .map(UUID::fromString)
            .collect(Collectors.toSet());

        //remove old child toys that are not in new list
        Set<Toys> currentChildren = new HashSet<>(parentToy.getChildToys());
        for (Toys child : currentChildren) {
            if (!newChildIds.contains(child.getId())) {
                parentToy.removeChild(child);
            }
        }

        //add new child toys
        for (UUID childId : newChildIds) {
            Toys child = toysRepository.findById(childId)
                    .orElseThrow(() -> new ToyNotFoundException(childId.toString()));

            // validate
            if (child.getChildToys() != null && !child.getChildToys().isEmpty()) {
                throw new BusinessException("A parent toy cannot be added as a child toy");
            }

            if(child.getParentToy() != null
                    && child.getParentToy().getId().equals(parentToy.getId())) {
                continue; // already a child of this parent
            }

            if (child.getId().equals(parentToy.getId())) {
                throw new IllegalArgumentException("Toy cannot be a child of itself");
            }

            if (child.getParentToy() != null
                    && !child.getParentToy().getId().equals(parentToy.getId())) {
                throw new IllegalArgumentException("Toy already belongs to another set");
            }

            parentToy.addChild(child);
        }

        return toyMapper.toResponse(parentToy);

    }

    @Override
    @Transactional
    public void deleteToySet(String parentToyId, int page, int size, String sortBy, String direction) {
        try {
            UUID id = UUID.fromString(parentToyId);
            Toys parentToy = toysRepository.findById(id)
                    .orElseThrow(() -> new ToyNotFoundException(parentToyId));

            parentToy.setStatus(Status.INACTIVE);
            toysRepository.save(parentToy);
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(parentToyId);
        }
    }


    //=============== Child Toy Management =================//

    @Override
    public Page<ToyResponseDTO> getChildToysByParentToy(String parentToyId, int page, int size, String sortBy, String direction) {
        // Validate page and size
        if (page < 0) {
            throw new IllegalArgumentException("Page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        // Create sort
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                sortBy
        );

        // Fetch parent toy
        UUID id = UUID.fromString(parentToyId);
        Toys parentToy = toysRepository.findById(id)
                .orElseThrow(() -> new ToyNotFoundException(parentToyId));

        // Fetch child toys by parent toy
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Toys> toysPage = toysRepository.findByParentToyId(parentToy.getId(), pageable);
        return toysPage.map(toyMapper::toResponse);
    }

    //=============== Standalone Toy Management =================//

    @Override
    public Page<ToyResponseDTO> getStandaloneToys(int page, int size, String sortBy, String direction) {
        // Validate page and size
        if (page < 0) {
            throw new IllegalArgumentException("Page must be >= 0");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Size must be between 1 and 100");
        }

        // Create sort
        Sort sort = Sort.by(
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC,
                sortBy
        );

        // Create pageable
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Toys> toysPage = toysRepository.findStandaloneToys(pageable);
        
        return toysPage.map(toyMapper::toResponse);
    }

}