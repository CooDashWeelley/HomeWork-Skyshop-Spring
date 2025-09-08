package org.skypro.SkyShop.model.basket;

import org.skypro.SkyShop.model.product.Product;

public class BasketItem {
    private final Product product;
    private final int value;

    public BasketItem(Product product, int value) {
        this.product = product;
        this.value = value;
    }
}
