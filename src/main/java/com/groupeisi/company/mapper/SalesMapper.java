package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;

public class SalesMapper {

    public SalesDto toDto(Sales entity) {
        if (entity == null) {
            return null;
        }
        SalesDto dto = new SalesDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
        }
        return dto;
    }

    public Sales toEntity(SalesDto dto, Product product) {
        if (dto == null) {
            return null;
        }
        return new Sales(dto.getId(), dto.getDateP(), dto.getQuantity(), product);
    }
}

