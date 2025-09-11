package org.skypro.SkyShop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.SkyShop.model.product.Product;
import org.skypro.SkyShop.model.product.SimpleProduct;
import org.skypro.SkyShop.service.SearchService;
import org.skypro.SkyShop.service.StorageService;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {
    private UUID testId;
    private Product testProduct;

    @Mock
    StorageService storageService;

    @InjectMocks
    SearchService searchService;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID();
        String testTitle = "abc";
        int testPrice = 10;
        testProduct = new SimpleProduct(testTitle, testPrice, testId);
    }


}
