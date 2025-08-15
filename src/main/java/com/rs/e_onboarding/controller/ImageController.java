package com.rs.e_onboarding.controller;

import com.rs.e_onboarding.Service.ImageRepository;
import com.rs.e_onboarding.entity.ImageEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/user/images")
class ImageController {

    @Autowired

    private ImageRepository imageRepository;
    // 上传图片
    @PostMapping("/upload")
    public ResponseEntity<String> uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("文件为空");
        }

        ImageEntity image = new ImageEntity();
        image.setName(file.getOriginalFilename());
        image.setImageData(file.getBytes());

        imageRepository.save(image);
        return ResponseEntity.ok("上传成功，ID: " + image.getId());
    }

    // 获取图片
    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {
        Optional<ImageEntity> imageOpt = imageRepository.findById(id);
        if (imageOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ImageEntity image = imageOpt.get();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG); // 或 MediaType.IMAGE_PNG
        return ResponseEntity.ok()
                .headers(headers)
                .body(image.getImageData());
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<byte[]> getImageByName(@PathVariable String name) {
        Optional<ImageEntity> imageOpt = imageRepository.findByName(name);
        if (imageOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ImageEntity image = imageOpt.get();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.IMAGE_JPEG); // 或 MediaType.IMAGE_PNG
        return ResponseEntity.ok()
                .headers(headers)
                .body(image.getImageData());
    }
}