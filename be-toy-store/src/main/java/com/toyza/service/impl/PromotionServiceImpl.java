package com.toyza.service.impl;

import com.toyza.dto.request.PromotionRequest;
import com.toyza.dto.response.PromotionResponse;
import com.toyza.entity.Branch;
import com.toyza.entity.Category;
import com.toyza.entity.Promotion;
import com.toyza.entity.Toys;
import com.toyza.enums.PromotionScope;
import com.toyza.enums.PromotionType;
import com.toyza.exception.BadRequestException;
import com.toyza.exception.NotFoundException;
import com.toyza.repository.BranchRepository;
import com.toyza.repository.CategoryRepository;
import com.toyza.repository.PromotionRepository;
import com.toyza.repository.ToysRepository;
import com.toyza.service.interfaces.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final ToysRepository toysRepository;
    private final CategoryRepository categoryRepository;
    private final BranchRepository branchRepository;

    // ================= CREATE =================
    @Override
    public PromotionResponse create(PromotionRequest request) {
        validateRequest(request);
        Promotion promotion = toEntity(request);
        return toResponse(promotionRepository.save(promotion));
    }

    // ================= UPDATE =================
    @Override
    public PromotionResponse update(UUID id, PromotionRequest request) {

        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Promotion not found"));

        validateRequest(request);

        // ===== Basic fields =====
        promotion.setName(request.getName());
        promotion.setType(request.getType());
        promotion.setDiscountPercentage(request.getDiscountPercentage());
        promotion.setDiscountAmount(request.getDiscountAmount());
        promotion.setBuyQuantity(request.getBuyQuantity());
        promotion.setGetQuantity(request.getGetQuantity());
        promotion.setStartDate(request.getStartDate());
        promotion.setEndDate(request.getEndDate());
        promotion.setPriority(request.getPriority());

        if (request.getEnabled() != null) {
            promotion.setEnabled(request.getEnabled());
        }

        // ===== IMPORTANT: clear old targets first =====
        promotion.getToys().clear();
        promotion.getCategories().clear();
        promotion.getBranches().clear();

        // ===== Scope & targets =====
        promotion.setScope(request.getScope());

        switch (request.getScope()) {
            case TOY -> promotion.setToys(resolveToys(request));
            case CATEGORY -> promotion.setCategories(resolveCategories(request));
            case BRANCH -> promotion.setBranches(resolveBranches(request));
            case GLOBAL -> {
                // nothing to bind
            }
        }

        return toResponse(promotionRepository.save(promotion));
    }

    // ================= DELETE =================
    @Override
    public void delete(UUID id) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Promotion not found"));

        promotionRepository.delete(promotion);
    }

    // ================= GET =================
    @Override
    public PromotionResponse getById(UUID id) {
        return promotionRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new NotFoundException("Promotion not found"));
    }

    @Override
    public List<PromotionResponse> getAll() {
        return promotionRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PromotionResponse> getActivePromotions() {
        return promotionRepository.findActivePromotions(LocalDateTime.now())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void setEnabled(UUID id, boolean enabled) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Promotion not found"));

        promotion.setEnabled(enabled);
        promotionRepository.save(promotion);
    }

    // ================= VALIDATION =================
    private void validateRequest(PromotionRequest request) {

        if (request.getStartDate().isAfter(request.getEndDate())) {
            throw new BadRequestException("Start date must be before end date");
        }

        validateType(request);
        validateScope(request);
    }

    private void validateType(PromotionRequest request) {

        PromotionType type = request.getType();

        switch (type) {
            case PERCENTAGE -> {
                if (request.getDiscountPercentage() == null
                        || request.getDiscountPercentage() <= 0
                        || request.getDiscountPercentage() > 100) {
                    throw new BadRequestException("Invalid discount percentage");
                }
            }
            case FIXED_AMOUNT -> {
                if (request.getDiscountAmount() == null
                        || request.getDiscountAmount().signum() <= 0) {
                    throw new BadRequestException("Invalid discount amount");
                }
            }
            case BUY_X_GET_Y -> {
                if (request.getBuyQuantity() == null || request.getBuyQuantity() <= 0
                        || request.getGetQuantity() == null || request.getGetQuantity() <= 0) {
                    throw new BadRequestException("Invalid buy/get configuration");
                }
            }
        }
    }

    private void validateScope(PromotionRequest request) {

        PromotionScope scope = request.getScope();

        switch (scope) {

            case GLOBAL -> {
                if ((request.getToyIds() != null && !request.getToyIds().isEmpty())
                        || (request.getCategoryIds() != null && !request.getCategoryIds().isEmpty())
                        || (request.getBranchIds() != null && !request.getBranchIds().isEmpty())) {

                    throw new BadRequestException("Global promotion must not bind any target");
                }
            }

            case TOY -> {
                if (request.getToyIds() == null || request.getToyIds().isEmpty()) {
                    throw new BadRequestException("Toy promotion must have toyIds");
                }
            }

            case CATEGORY -> {
                if (request.getCategoryIds() == null || request.getCategoryIds().isEmpty()) {
                    throw new BadRequestException("Category promotion must have categoryIds");
                }
            }

            case BRANCH -> {
                if (request.getBranchIds() == null || request.getBranchIds().isEmpty()) {
                    throw new BadRequestException("Branch promotion must have branchIds");
                }
            }
        }
    }


    // ================= MAPPER =================
    private Promotion toEntity(PromotionRequest request) {
        return Promotion.builder()
                .name(request.getName())
                .type(request.getType())
                .scope(request.getScope())
                .discountPercentage(request.getDiscountPercentage())
                .discountAmount(request.getDiscountAmount())
                .buyQuantity(request.getBuyQuantity())
                .getQuantity(request.getGetQuantity())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .priority(request.getPriority())
                .enabled(Boolean.TRUE.equals(request.getEnabled()))
                .toys(resolveToys(request))
                .categories(resolveCategories(request))
                .branches(resolveBranches(request))
                .build();
    }

    private PromotionResponse toResponse(Promotion promotion) {
        return PromotionResponse.builder()
                .id(promotion.getId())
                .name(promotion.getName())
                .type(promotion.getType())
                .scope(promotion.getScope())
                .discountPercentage(promotion.getDiscountPercentage())
                .discountAmount(promotion.getDiscountAmount())
                .buyQuantity(promotion.getBuyQuantity())
                .getQuantity(promotion.getGetQuantity())
                .startDate(promotion.getStartDate())
                .endDate(promotion.getEndDate())
                .priority(promotion.getPriority())
                .enabled(promotion.isEnabled())
                .build();
    }

    // ================= RESOLVER =================
    private Set<Toys> resolveToys(PromotionRequest request) {
        if (request.getToyIds() == null || request.getToyIds().isEmpty()) {
            return Set.of();
        }
        return toysRepository.findAllById(request.getToyIds())
                .stream()
                .collect(Collectors.toSet());
    }

    private Set<Category> resolveCategories(PromotionRequest request) {
        if (request.getCategoryIds() == null || request.getCategoryIds().isEmpty()) {
            return Set.of();
        }
        return categoryRepository.findAllById(request.getCategoryIds())
                .stream()
                .collect(Collectors.toSet());
    }

    private Set<Branch> resolveBranches(PromotionRequest request) {
        if (request.getBranchIds() == null || request.getBranchIds().isEmpty()) {
            return Set.of();
        }
        return branchRepository.findAllById(request.getBranchIds())
                .stream()
                .collect(Collectors.toSet());
    }
}
