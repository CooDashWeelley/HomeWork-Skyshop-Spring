package org.skypro.SkyShop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private static final int PRICE = 10;

    public FixPriceProduct(String title, UUID id) {
        super(title, id);
    }

    @Override
    @JsonIgnore
    public String getContentType() {
        return "FixPriceProduct";
    }


    @Override
    public int getPrice() {
        return PRICE;
    }


    @Override
    public boolean isSpecial() {
        return true;
    }


    @Override
    public String toString() {
        return "FixPriceProduct{" +
                "title=" + getTitle() +
                ", Fix Price=" + PRICE +
                "}";
    }
}
