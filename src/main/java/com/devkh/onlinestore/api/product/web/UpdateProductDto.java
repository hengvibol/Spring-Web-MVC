package com.devkh.onlinestore.api.product.web;

public record UpdateProductDto(String name,
                               String description,
                               Integer categoryId) {
}
