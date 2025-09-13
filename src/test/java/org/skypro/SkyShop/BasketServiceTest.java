package org.skypro.SkyShop;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.SkyShop.exception.NoSuchProductException;
import org.skypro.SkyShop.model.basket.BasketItem;
import org.skypro.SkyShop.model.basket.ProductBasket;
import org.skypro.SkyShop.model.product.SimpleProduct;
import org.skypro.SkyShop.service.BasketService;
import org.skypro.SkyShop.service.StorageService;

import java.util.*;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {
    private UUID testId;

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
    public void testAddProductById_whenProductIsNull_thenThrowNoSuchProductException() {
        Mockito.when(storageService.getProductById(testId)).thenReturn(Optional.empty());
        Assertions.assertThrows(NoSuchProductException.class, () ->
                basketService.addProductById(testId));
    }

    @Test
    public void testAddProductById_whenProductExists_thenProductAddToBasket() {
        SimpleProduct product1 = mock(SimpleProduct.class);
        Mockito.when(storageService.getProductById(testId)).thenReturn(Optional.of(product1));
        basketService.addProductById(testId);
        Mockito.verify(storageService).getProductById(testId);
        Mockito.verify(productBasket).addToBasket(testId);
    }

    @Test
    public void testGetUserBasket_whenProductBasketEmpty_thenReturnsEmptyBasket() {
        Mockito.when(productBasket.getBasket()).thenReturn(new HashMap<>());
        Assertions.assertTrue(basketService.getUserBasket().getBasketItemList().isEmpty());
        Mockito.verifyNoInteractions(storageService);
    }

    @Test
    public void testGetUserBasket_whenBasketNotEmpty_thenReturnsBasket() {
        UUID testId1 = UUID.randomUUID();
        UUID testId2 = UUID.randomUUID();
        SimpleProduct product1 = new SimpleProduct("test1", 10, testId1);
        SimpleProduct product2 = new SimpleProduct("test2", 20, testId2);
        Mockito.when(storageService.getProductById(testId1)).thenReturn(Optional.of(product1));
        Mockito.when(storageService.getProductById(testId2)).thenReturn(Optional.of(product2));
        Map<UUID, Integer> testMap = new HashMap<>();
        testMap.put(testId1, 1);
        testMap.put(testId2, 2);
        Mockito.when(productBasket.getBasket()).thenReturn(testMap);

        basketService.getUserBasket();

        List<BasketItem> result = basketService.getUserBasket().getBasketItemList();
        Assertions.assertFalse(result.isEmpty());
        Assertions.assertEquals(2, result.size());
        Assertions.assertTrue(result.stream()
                .anyMatch(e -> e.getProduct().equals(product1) &&
                        e.getNumberOf() == 1));
        Assertions.assertTrue(result.stream()
                .anyMatch(e -> e.getProduct().equals(product2) &&
                        e.getNumberOf() == 2));
    }
}
