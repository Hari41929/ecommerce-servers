package com.ecomm.user_product.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecomm.user_product.model.PdtEcom;
import com.ecomm.user_product.repository.ProductRepo;

@Service
public class ProductService {

    @Autowired
    private ProductRepo pdtRepo;

    public ResponseEntity<?> savePdt(PdtEcom pdt) {
        try {
            pdtRepo.save(pdt);
            return ResponseEntity.ok("Product has been saved Successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("error saving product");
        }
    }    


    public List<PdtEcom> getPdtByuserId(long id) {
        return pdtRepo.findByUserId(id);
    }

    public ResponseEntity<?> deletepdt(int id) {
        try {
            pdtRepo.deleteById(id);
            return ResponseEntity.ok("The Product deleted");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error Deleting the product");
        }
    }


    public ResponseEntity<?> getAllproducts() {
    try {
        List<PdtEcom> products = pdtRepo.findAll();
        return ResponseEntity.ok(products);
    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.badRequest().body("Error fetching products");
    }
}

}
