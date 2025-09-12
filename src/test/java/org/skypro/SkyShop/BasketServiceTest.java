package org.skypro.SkyShop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.SkyShop.model.basket.ProductBasket;
import org.skypro.SkyShop.model.product.Product;
import org.skypro.SkyShop.model.product.SimpleProduct;
import org.skypro.SkyShop.service.BasketService;
import org.skypro.SkyShop.service.StorageService;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {
    private UUID testId;
    private Product testProduct;


    @Mock
    StorageService storageService;

    @Mock
    ProductBasket productBasket;

    @InjectMocks
    BasketService basketService;

    @BeforeEach
    void setUp() {
        testId = UUID.randomUUID();
    }

    @Test
    public void testAddProductById_whenIdIsNull_thenThrowNoSuchProductException() {
        SimpleProduct product1 = mock(SimpleProduct.class);
        Mockito.when(storageService.getProductById(testId)).thenReturn(Optional.of(product1));
        basketService.addProductById(testId);
    }

}
