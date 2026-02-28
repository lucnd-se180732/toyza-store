package com.toyza.dto.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateToyWithImagesRequestDTO {
    private String name;
    private String description;
    private BigDecimal price;
    private String sku;
    private String status;
    private UUID categoryId;
    private UUID parentToyId;
    
    // List of files
    private List<MultipartFile> images;
    
    // Index của ảnh chính (0-based), ví dụ: 0 có nghĩa ảnh thứ nhất là primary
    private Integer primaryImageIndex;
}
