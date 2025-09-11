package org.skypro.SkyShop.controller;

import org.skypro.SkyShop.error.ShopError;
import org.skypro.SkyShop.exception.NoSuchProductException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ShopControllerAdvice {
    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> handleNoSuchProductException(NoSuchProductException e) {
        ShopError shopError = new ShopError("PRODUCT_NOT_FOUND", "продукт не найден");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(shopError);
    }
}
