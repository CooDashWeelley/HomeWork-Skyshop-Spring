package org.skypro.SkyShop.model.basket;

import java.util.List;

public class UserBasket {
    private final List<BasketItem> basketItemList;
    private final int total;

    public UserBasket(List<BasketItem> basketItem) {
        this.basketItemList = basketItem;
        this.total = basketItemList.stream()
                .mapToInt(e -> e.getProduct().getPrice() * e.getNumberOf())
                .sum();
    }

    public List<BasketItem> getBasketItemList() {
        return basketItemList;
    }

    public int getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "UserBasket{" +
                "basketItemList=" + basketItemList +
                ", total=" + total +
                '}';
    }
}
