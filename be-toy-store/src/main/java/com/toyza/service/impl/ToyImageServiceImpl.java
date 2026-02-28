package com.toyza.service.impl;

import com.toyza.dto.request.ToyImageRequestDTO;
import com.toyza.dto.response.ToyImageResponseDTO;
import com.toyza.entity.ToyImage;
import com.toyza.entity.Toys;
import com.toyza.exception.ToyNotFoundException;
import com.toyza.exception.ToyImageNotFoundException;
import com.toyza.exception.ToyImageConflictException;
import com.toyza.mapper.ToyImageMapper;
import com.toyza.repository.ToyImageRepository;
import com.toyza.repository.ToysRepository;
import com.toyza.service.interfaces.ToyImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ToyImageServiceImpl implements ToyImageService {

    private final ToyImageRepository toyImageRepository;
    private final ToysRepository toysRepository;
    private final ToyImageMapper toyImageMapper;

    @Override
    @Transactional
    public ToyImageResponseDTO addToyImage(String toyId, ToyImageRequestDTO toyImageRequestDTO) {
        try {
            UUID id = UUID.fromString(toyId);
            Toys toy = toysRepository.findById(id)
                    .orElseThrow(() -> ToyNotFoundException.withMessage(toyId));

            // Check if existing primary image
            if (Boolean.TRUE.equals(toyImageRequestDTO.getIsPrimary())) {
                boolean hasPrimary = toyImageRepository.existsByToyIdAndIsPrimaryTrue(id);
                if (hasPrimary) {
                    throw ToyImageConflictException.primaryImageAlreadyExists(toyId);
                }
            }

            ToyImage toyImage = toyImageMapper.toEntity(toyImageRequestDTO);
            toyImage.setToy(toy);

            ToyImage saved = toyImageRepository.save(toyImage);
            return toyImageMapper.toResponse(saved);
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    public List<ToyImageResponseDTO> getToyImages(String toyId) {
        try {
            UUID id = UUID.fromString(toyId);
            
            if (!toysRepository.existsById(id)) {
                throw new ToyNotFoundException(toyId);
            }

            return toyImageRepository.findByToyId(id).stream()
                    .map(toyImageMapper::toResponse)
                    .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    public ToyImageResponseDTO getPrimaryImage(String toyId) {
        try {
            UUID id = UUID.fromString(toyId);
            
            if (!toysRepository.existsById(id)) {
                throw new ToyNotFoundException(toyId);
            }

            ToyImage primaryImage = toyImageRepository.findByToyIdAndIsPrimaryTrue(id)
                    .orElseThrow(() -> ToyImageNotFoundException.primaryImageNotFound(toyId));
            
            return toyImageMapper.toResponse(primaryImage);
        } catch (IllegalArgumentException e) {
            throw new ToyNotFoundException(toyId);
        }
    }

    @Override
    @Transactional
    public ToyImageResponseDTO updateToyImage(Long imageId, ToyImageRequestDTO toyImageRequestDTO) {
        ToyImage toyImage = toyImageRepository.findById(imageId)
                .orElseThrow(() -> new ToyImageNotFoundException(imageId));

        // Check if updating to primary image
        if (Boolean.TRUE.equals(toyImageRequestDTO.getIsPrimary()) && !toyImage.getIsPrimary()) {
            UUID toyId = toyImage.getToy().getId();
            boolean hasPrimary = toyImageRepository.existsByToyIdAndIsPrimaryTrue(toyId);
            if (hasPrimary) {
                throw ToyImageConflictException.primaryImageAlreadyExists(toyId.toString());
            }
        }

        toyImage.setImageUrl(toyImageRequestDTO.getImageUrl());
        toyImage.setIsPrimary(toyImageRequestDTO.getIsPrimary());

        ToyImage saved = toyImageRepository.save(toyImage);
        return toyImageMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteToyImage(Long imageId) {
        if (!toyImageRepository.existsById(imageId)) {
            throw new ToyImageNotFoundException(imageId);
        }
        toyImageRepository.deleteById(imageId);
    }
}
