package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;

public class PurchasesMapper {

    public PurchasesDto toDto(Purchases entity) {
        if (entity == null) {
            return null;
        }
        PurchasesDto dto = new PurchasesDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
        }
        return dto;
    }

    public Purchases toEntity(PurchasesDto dto, Product product) {
        if (dto == null) {
            return null;
        }
        return new Purchases(dto.getId(), dto.getDateP(), dto.getQuantity(), product);
    }
}

