package com.ecomm.user_product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecomm.user_product.model.Upload;
import com.ecomm.user_product.repository.UploadRepo;

@Service
public class UploadService {

    @Autowired
    private UploadRepo uploadRepo;

    // ✅ Check if upload exists for user
    public Upload isPresent(int userId) {
        return uploadRepo.findByUserId((long) userId);
    }

    // ✅ Save or update upload record
    public ResponseEntity<String> saveUpload(Upload myUpload) {
        try {
            uploadRepo.save(myUpload);
            return ResponseEntity.ok("Saved Successfully");
        } catch (Exception e) {
            return ResponseEntity
                .badRequest()
                .body("Error saving upload: " + e.getMessage());
        }
    }
}
