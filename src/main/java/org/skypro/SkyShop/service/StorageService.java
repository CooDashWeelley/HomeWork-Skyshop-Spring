package org.skypro.SkyShop.service;

import org.skypro.SkyShop.model.article.Article;
import org.skypro.SkyShop.model.product.DiscountedProduct;
import org.skypro.SkyShop.model.product.FixPriceProduct;
import org.skypro.SkyShop.model.product.Product;
import org.skypro.SkyShop.model.product.SimpleProduct;
import org.skypro.SkyShop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class StorageService {
    private final Map<UUID, Product> productStorage;
    private final Map<UUID, Article> articleStorage;

    public StorageService() {
        this.productStorage = new HashMap<>();
        this.articleStorage = new HashMap<>();
        fillStorage();
    }

    public StorageService(Map<UUID, Product> productStorage, Map<UUID, Article> articleStorage) {
        this.productStorage = productStorage;
        this.articleStorage = articleStorage;
    }

    public List<Product> getProductStorage() {
        return productStorage.values().stream()
                .toList();
    }

    public List<Article> getArticleStorage() {
        return articleStorage.values().stream()
                .toList();
    }

    public Collection<Searchable> getAllSearchables() {
        return Stream.of(getArticleStorage(), getProductStorage())
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(productStorage.get(id));
    }

    public void addItem(Product product) {
        if (product != null) {
            productStorage.put(product.getId(), product);
        }
    }

    public void addItem(Article article) {
        if (article != null) {
            articleStorage.put(article.getId(), article);
        }
    }

    public void fillStorage() {
        Article article1 = new Article("article one", UUID.randomUUID());
        Article article2 = new Article("article 2", UUID.randomUUID());
        Article article3 = new Article("article three", UUID.randomUUID());
        Article article4 = new Article("article four", UUID.randomUUID());
        Article article5 = new Article("article five", UUID.randomUUID());
        Article article6 = new Article("article without number", UUID.randomUUID());

        articleStorage.put(article1.getId(), article1);
        articleStorage.put(article2.getId(), article2);
        articleStorage.put(article3.getId(), article3);
        articleStorage.put(article4.getId(), article4);
        articleStorage.put(article5.getId(), article5);
        articleStorage.put(article6.getId(), article6);

        SimpleProduct abc = new SimpleProduct("abc", 1, UUID.randomUUID());
        SimpleProduct abc1 = new SimpleProduct("abc", 2, UUID.randomUUID());
        SimpleProduct abc2 = new SimpleProduct("abc", 3, UUID.randomUUID());
        SimpleProduct abc3 = new SimpleProduct("abc", 4, UUID.randomUUID());
        DiscountedProduct product1 = new DiscountedProduct("bcd", 2, 50, UUID.randomUUID());
        DiscountedProduct product2 = new DiscountedProduct("bgt", 5, 25, UUID.randomUUID());
        SimpleProduct product3 = new SimpleProduct("cde", 3, UUID.randomUUID());
        SimpleProduct product4 = new SimpleProduct("nhy", 6, UUID.randomUUID());
        FixPriceProduct product5 = new FixPriceProduct("vfr", UUID.randomUUID());

        productStorage.put(abc.getId(), abc);
        productStorage.put(abc1.getId(), abc1);
        productStorage.put(abc2.getId(), abc2);
        productStorage.put(abc3.getId(), abc3);
        productStorage.put(product1.getId(), product1);
        productStorage.put(product2.getId(), product2);
        productStorage.put(product3.getId(), product3);
        productStorage.put(product4.getId(), product4);
        productStorage.put(product5.getId(), product5);
    }
}
