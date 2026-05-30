package com.example.aopdemo;

import com.example.aopdemo.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class SecurityAspectTests {

    @Autowired
    private ProductService productService;

    @Test
    void addProduct_isBlocked_whenUserIsNotAdmin() {
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> productService.addProduct("iPhone 15"));

        assertTrue(exception.getMessage().contains("TRUY CAP BI TU CHOI"));
    }

    @Test
    void getProduct_isAllowed_whenMethodDoesNotMatchAddPattern() {
        String result = productService.getProduct("iPhone 15");

        assertEquals("Product: iPhone 15", result);
    }
}


