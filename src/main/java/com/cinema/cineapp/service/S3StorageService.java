package com.cinema.cineapp.service;

import org.springframework.web.multipart.MultipartFile;

public interface S3StorageService {
    public String uploadImage(MultipartFile file);
}
