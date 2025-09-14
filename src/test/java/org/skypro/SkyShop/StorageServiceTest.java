package org.skypro.SkyShop;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.SkyShop.model.product.Product;
import org.skypro.SkyShop.model.product.SimpleProduct;
import org.skypro.SkyShop.service.StorageService;

import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;

public class StorageServiceTest {

    private StorageService storageService;
    private UUID testId;
    private Product testProduct;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID();
        String testTitle = "abc";
        int testPrice = 10;
        testProduct = new SimpleProduct(testTitle, testPrice, testId);
        storageService = new StorageService(new HashMap<>(), new HashMap<>());
        storageService.addItem(testProduct);
    }

    @Test
    public void whenIdIsNull_thenGetProductByIdReturnsEmptyOptional() {
        UUID id = null;
        Assertions.assertTrue(storageService.getProductById(id).isEmpty());
    }

    @Test
    public void whenIdIsIncorrect_thenGetProductByIdReturnEmptyOptional() {
        UUID incorrectId = UUID.randomUUID();
        Optional<Product> result = storageService.getProductById(incorrectId);
        Assertions.assertTrue(result.isEmpty());
    }

    @Test
    public void whenStorageIsEmpty_thenGetProductByIdReturnsEmptyOptional() {
        storageService = new StorageService(new HashMap<>(), new HashMap<>());
        Assertions.assertTrue(storageService.getProductById(testId).isEmpty());
    }

    @Test
    public void whenIdIsRight_thenGetProductByIdReturnsOptionalWithProduct() {
        Optional<Product> result = storageService.getProductById(testId);
        Assertions.assertTrue(result.isPresent());
        Assertions.assertEquals(testProduct, result.get());
    }

}
