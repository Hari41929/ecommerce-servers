package com.ecomm.user_product.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecomm.user_product.FeignInterface.AuthInterface;
import com.ecomm.user_product.model.Upload;
import com.ecomm.user_product.model.UserEcom;
import com.ecomm.user_product.service.UploadService;
import com.ecomm.user_product.service.UserProfileService;
import com.netflix.discovery.converters.Auto;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/profile")
public class UserProfileController {

    @Autowired
    private AuthInterface authInterface;

    @Autowired
    private UploadService uploadService;

    @Autowired
    private UserProfileService uProfileService;

@PostMapping("/update-profile")
public ResponseEntity<?> updateprofile(
        @RequestPart("user") UserEcom profileUser,
        @RequestPart("file") MultipartFile file,
        @RequestHeader("Authorization") String authorizationHeader) throws IOException {

    String token = extractToken(authorizationHeader);
    int userId = authInterface.userId(token);
    profileUser.setUserId(userId);

    // Only update profile if it doesn't exist
    UserEcom existingProfile = uProfileService.getProfile(userId);
    if (existingProfile == null) {
        uProfileService.addProfile(profileUser); // create new
    } else {
        uProfileService.updateProfile(profileUser); 
    }

    // Upload directory setup
    String uploadDir = "upload/";
    File directory = new File(uploadDir);
    if (!directory.exists()) {
        directory.mkdirs();
    }

    String uniqueFileName = userId + "_" + file.getOriginalFilename();
    Path filePath = Paths.get(uploadDir + uniqueFileName);
    Files.write(filePath, file.getBytes());

    // Upload table update logic
    Upload curUpload = uploadService.isPresent(userId);
    if (curUpload == null) {
        curUpload = new Upload();
        curUpload.setUserId((long) userId); // Only set this during creation
    }

    // Always update file-related fields
    curUpload.setFileName(file.getOriginalFilename());
    curUpload.setFilePath(uploadDir + uniqueFileName);
    curUpload.setFileSize(file.getSize());
    curUpload.setFileType(file.getContentType());
    curUpload.setUploadedAt(LocalDateTime.now());

    uploadService.saveUpload(curUpload);

    return ResponseEntity.ok("File successfully uploaded and stored: " + file.getOriginalFilename());
}

    private String extractToken(String authorizationHeader) {
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            return authorizationHeader.substring(7).trim();
        }
        throw new IllegalArgumentException("Invalid Authorization header format. Must start with 'Bearer '.");
    }


    @GetMapping("/fetch-profile")
    public ResponseEntity<?> fetchprofile(@RequestHeader("Authorization") String authToken) {
        String token = extractToken(authToken);
        int userId = authInterface.userId(token);

        UserEcom userProfile = uProfileService.getProfile(userId);
        if (userProfile == null) {
            return ResponseEntity.notFound().build();
        }

        // Fetch file path from Upload table
        Upload upload = uploadService.isPresent(userId);
        String filePath = (upload != null) ? upload.getFilePath() : null;

        // Build response with profile and file path
        return ResponseEntity.ok(new java.util.HashMap<String, Object>() {{
            put("profile", userProfile);
            put("filePath", filePath);
        }});
    }
    
}
