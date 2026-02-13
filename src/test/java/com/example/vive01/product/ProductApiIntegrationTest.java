package com.example.vive01.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.example.vive01.global.exception.Exception404;
import com.example.vive01.product.dto.ProductCreateRequest;
import com.example.vive01.product.dto.ProductResponse;
import com.example.vive01.product.dto.ProductUpdateRequest;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class ProductApiIntegrationTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository.deleteAll();
    }

    @Test
    void createAndListProduct() {
        productService.createProduct(new ProductCreateRequest("Notebook", 1200000, 5));

        List<ProductResponse> products = productService.findProducts();

        assertEquals(1, products.size());
        assertEquals("Notebook", products.get(0).name());
        assertEquals(1200000, products.get(0).price());
        assertEquals(5, products.get(0).stock());
    }

    @Test
    void findByIdAndNotFound() {
        ProductResponse created = productService.createProduct(new ProductCreateRequest("Mouse", 30000, 10));

        ProductResponse found = productService.findProductById(created.id());
        assertEquals("Mouse", found.name());

        Exception404 ex = assertThrows(Exception404.class, () -> productService.findProductById(9999L));
        assertEquals("Product not found", ex.getMessage());
    }

    @Test
    void updatePriceAndStock() {
        ProductResponse created = productService.createProduct(new ProductCreateRequest("Keyboard", 50000, 20));

        ProductResponse updated = productService.updateProduct(created.id(), new ProductUpdateRequest(45000, 15));

        assertEquals(created.id(), updated.id());
        assertEquals("Keyboard", updated.name());
        assertEquals(45000, updated.price());
        assertEquals(15, updated.stock());
    }
}
