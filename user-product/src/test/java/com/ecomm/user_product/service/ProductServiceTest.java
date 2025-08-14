package com.ecomm.user_product.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import com.ecomm.user_product.model.PdtEcom;
import com.ecomm.user_product.repository.ProductRepo;
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @InjectMocks
    ProductService pdtServ;
    @Mock
    ProductRepo productRepo;

    @BeforeAll
    public void summa() {
        System.out.println("hello world");
    }

    
    // @DisplayName("hello da punda pass aniya ?")
    @Test
    void testSavePdt() {
        PdtEcom pdt = new PdtEcom();

        pdt.setName("sample Item");
        pdt.setPrice(89.9);
        pdt.setStock(999);

        when(productRepo.save(any(PdtEcom.class))).thenReturn(pdt);

        ResponseEntity<?> response = pdtServ.savePdt(pdt);
        
        verify(productRepo).save(any(PdtEcom.class));
        // assertEquals(200, response.getStatusCode());
        assertEquals("Product has been saved Successfully", response.getBody());
        
    }
}
