package com.bni.receive_file.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

@RestController
public class FileUploadController {

    private static final String UPLOAD_DIR = "uploads";

    @PostMapping("/upload")
    public ResponseEntity<String> handleFileUpload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty.");
        }

        try {
            // Dapatkan direktori kerja saat ini dan gabungkan dengan UPLOAD_DIR
            String currentDirectory = System.getProperty("user.dir");
            Path uploadPath = Paths.get(currentDirectory, UPLOAD_DIR);
            
            // Pastikan direktori 'uploads' ada, jika tidak, buat
            File uploadDir = uploadPath.toFile();
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            // Dapatkan nama file yang diunggah
            String fileName = file.getOriginalFilename();

            // Tentukan jalur lengkap untuk menyimpan file
            Path filePath = Paths.get(uploadPath.toString(), fileName);

            // Simpan file secara fisik
            file.transferTo(filePath.toFile());

            // Log informasi file yang diterima
            System.out.println("Received and saved file: " + fileName);
            System.out.println("File size: " + file.getSize() + " bytes");
            System.out.println("File saved to: " + filePath.toAbsolutePath());

            return ResponseEntity.ok("File '" + fileName + "' uploaded successfully.");

        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to upload file due to an I/O error.");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Failed to upload file.");
        }
    }
}