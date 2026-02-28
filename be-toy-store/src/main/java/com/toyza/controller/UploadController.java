package com.toyza.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.toyza.service.CloudinaryService;

@RestController
@RequestMapping("/api/upload")
public class UploadController {

    private final CloudinaryService cloudinaryService;

    public UploadController(CloudinaryService cloudinaryService) {
        this.cloudinaryService = cloudinaryService;
    }

    @PostMapping
    public String upload(@RequestParam("file") MultipartFile file) throws Exception {
        return cloudinaryService.uploadImage(file);
    }
}

