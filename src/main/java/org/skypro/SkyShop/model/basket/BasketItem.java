package org.skypro.SkyShop.model.basket;

import org.skypro.SkyShop.model.product.Product;

public class BasketItem {
    private final Product product;
    private final int numberOf;

    public BasketItem(Product product, int numberOf) {
        this.product = product;
        this.numberOf = numberOf;
    }

    public Product getProduct() {
        return product;
    }

    public int getNumberOf() {
        return numberOf;
    }

    @Override
    public String toString() {
        return "BasketItem{" +
                "product=" + product +
                ", numberOf=" + numberOf +
                '}';
    }
}
