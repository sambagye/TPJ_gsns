package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;

public class ProductMapper {

    public ProductDto toDto(Product entity) {
        if (entity == null) {
            return null;
        }
        ProductDto dto = new ProductDto();
        dto.setRef(entity.getRef());
        dto.setName(entity.getName());
        dto.setStock(entity.getStock());
        return dto;
    }

    public Product toEntity(ProductDto dto) {
        if (dto == null) {
            return null;
        }
        return new Product(dto.getRef(), dto.getName(), dto.getStock());
    }
}

