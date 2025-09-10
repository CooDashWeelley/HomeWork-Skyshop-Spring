package org.skypro.SkyShop.controller;

import org.skypro.SkyShop.exception.NoSuchProductException;
import org.skypro.SkyShop.model.article.Article;
import org.skypro.SkyShop.model.basket.UserBasket;
import org.skypro.SkyShop.model.product.Product;
import org.skypro.SkyShop.model.search.SearchResult;
import org.skypro.SkyShop.service.BasketService;
import org.skypro.SkyShop.service.SearchService;
import org.skypro.SkyShop.service.StorageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.UUID;

@RestController
public class ShopController {

    public final StorageService storageService;
    public SearchService searchService;
    public BasketService basketService;

    public ShopController(
            StorageService storageService,
            SearchService searchService,
            BasketService basketService
    ) {
        this.storageService = storageService;
        this.searchService = searchService;
        this.basketService = basketService;
    }

    @GetMapping
    public String hello() {
        return "hello";
    }

    @GetMapping("/products")
    public Collection<Product> getAllProducts() {
        return storageService.getProductStorage();
    }

    @GetMapping("/articles")
    public Collection<Article> getAllArticles() {
        return storageService.getArticleStorage();
    }

    @GetMapping("/search")
    public Collection<SearchResult> getAllSearchables(@RequestParam(name = "pattern", required = true) String pattern) {
        return searchService.search(pattern);
    }

    @GetMapping("/basket/{id}")
    public String addProduct(@PathVariable("id") UUID id) {
        basketService.addProductById(id);
        return "Продукт успешно добавлен";
    }

    @GetMapping("/basket")
    public UserBasket getUserBasket() {
        return basketService.getUserBasket();
    }
}
