package org.skypro.SkyShop.service;

import org.skypro.SkyShop.exception.NoSuchProductException;
import org.skypro.SkyShop.model.basket.BasketItem;
import org.skypro.SkyShop.model.basket.ProductBasket;
import org.skypro.SkyShop.model.basket.UserBasket;
import org.skypro.SkyShop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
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

    public void addProductById(UUID id) {
        Optional<Product> product = storageService.getProductById(id);
        if (product.isPresent()) {
            productBasket.addToBasket(id);
        } else {
            throw new NoSuchProductException();
        }
    }

    public UserBasket getUserBasket() {
        List<BasketItem> basketItemList = productBasket.getBasket().entrySet().stream()
                .flatMap(e -> storageService.getProductById(e.getKey())
                        .map(p -> new BasketItem(p, e.getValue())).stream())
                .toList();
        return new UserBasket(basketItemList);
    }


}
