package org.skypro.SkyShop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.SkyShop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable, Comparable<Searchable> {
    private String title;
    private final String contentType;
    private final UUID id;

    public Product(String title, UUID id) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("name is null or empty");
        } else {
            this.title = title;
            this.id = id;
            this.contentType = getContentType();
        }
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public abstract String getContentType();

    public abstract int getPrice();

    @JsonIgnore
    public abstract boolean isSpecial();

    @Override
    public String toString() {
        return "Product: " + getTitle() + ", price: " + getPrice();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(title, product.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle());
    }

    @Override
    @JsonIgnore
    public String getSearchTerm() {
        return this.title;
    }

    @Override
    public int compareTo(Searchable o) {
        return title.compareTo(o.getSearchTerm());
    }

    @Override
//    @JsonIgnore
    public UUID getId() {
        return this.id;
    }
}
