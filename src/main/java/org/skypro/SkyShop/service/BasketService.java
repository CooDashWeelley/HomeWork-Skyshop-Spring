package org.skypro.SkyShop.service;

import org.skypro.SkyShop.model.basket.ProductBasket;
import org.skypro.SkyShop.model.product.Product;

import java.util.Optional;
import java.util.UUID;

public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(
            ProductBasket productBasket,
            StorageService storageService
    ) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProductById(UUID id, Integer value) {
        Optional<Product> product = storageService.getProductById(id);
        if (product.isPresent()) {
            throw new IllegalArgumentException();
        } else {
            productBasket.addToBasket(id, value);
        }
    }


}
