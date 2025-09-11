package org.skypro.SkyShop.exception;

public class NoSuchProductException extends RuntimeException{
    public NoSuchProductException() {
        super("Нет продукта с таким ID");
    }
}
