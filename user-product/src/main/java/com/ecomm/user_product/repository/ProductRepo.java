package com.ecomm.user_product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecomm.user_product.model.PdtEcom;
import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<PdtEcom,Integer> {
    List<PdtEcom> findByUserId(Long userId);
}
