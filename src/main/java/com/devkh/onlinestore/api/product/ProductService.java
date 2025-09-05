package com.devkh.onlinestore.api.product;

import com.devkh.onlinestore.api.product.web.UpdateProductDto;
import com.devkh.onlinestore.api.product.web.CreateProductDto;
import com.devkh.onlinestore.api.product.web.ProductDto;

import java.util.List;

public interface ProductService {
    void createNew(CreateProductDto createProductDto);

    void updateByUui(String uuid, UpdateProductDto updateProductDto);

    void deleteByUuid(String uuid);
    List<ProductDto> findAll();

    ProductDto findByUuid(String uuid);
}
