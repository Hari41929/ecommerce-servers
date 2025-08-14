package com.ecomm.user_product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecomm.user_product.model.Upload;

@Repository
public interface UploadRepo extends JpaRepository<Upload,Integer> {
    Upload findByUserId(Long userId);
}
