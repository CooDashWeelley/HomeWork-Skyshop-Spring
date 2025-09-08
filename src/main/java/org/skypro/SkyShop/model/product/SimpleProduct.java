package org.skypro.SkyShop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public class SimpleProduct extends Product {
    private int price;

    public SimpleProduct(String title, int price, UUID id) {
        super(title, id);
        if (price < 1) {
            throw new IllegalArgumentException("price less 1");
        } else {
            this.price = price;
        }
    }

    @Override
    @JsonIgnore
    public String getContentType() {
        return "SimpleProduct";
    }


    @Override
    public int getPrice() {
        return this.price;
    }


    @Override
    public boolean isSpecial() {
        return false;
    }


    @Override
    public String toString() {
        return "SimpleProduct{" +
                "title=" + getTitle() +
                ", price=" + price +
                '}';
    }
}
