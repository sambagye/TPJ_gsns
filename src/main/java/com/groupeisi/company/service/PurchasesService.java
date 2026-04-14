package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.PurchasesDao;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;
import com.groupeisi.company.mapper.PurchasesMapper;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class PurchasesService {

    private static final Logger LOGGER = Logger.getLogger(PurchasesService.class.getName());

    private final PurchasesDao purchasesDao;
    private final ProductDao productDao;
    private final PurchasesMapper purchasesMapper;

    public PurchasesService() {
        this.purchasesDao = new PurchasesDao();
        this.productDao = new ProductDao();
        this.purchasesMapper = new PurchasesMapper();
    }

    // Constructeur pour les tests unitaires (injection de dépendances)
    PurchasesService(PurchasesDao purchasesDao, ProductDao productDao, PurchasesMapper purchasesMapper) {
        this.purchasesDao = purchasesDao;
        this.productDao = productDao;
        this.purchasesMapper = purchasesMapper;
    }

    public List<PurchasesDto> getAll() {
        LOGGER.info("Service - getAll purchases");
        return purchasesDao.findAll().stream()
                .map(purchasesMapper::toDto)
                .collect(Collectors.toList());
    }

    public void add(PurchasesDto dto) {
        LOGGER.info("Service - add purchase for product=" + dto.getProductRef());
        Optional<Product> productOpt = productDao.findByRef(dto.getProductRef());

        if (!productOpt.isPresent()) {
            LOGGER.warning("Product not found for purchase: " + dto.getProductRef());
            return;
        }

        if (dto.getDateP() == null) {
            dto.setDateP(new Date());
        }

        Purchases purchase = purchasesMapper.toEntity(dto, productOpt.get());
        purchasesDao.save(purchase);

        // update product stock (increase)
        Product product = productOpt.get();
        product.setStock(product.getStock() + dto.getQuantity());
        productDao.save(product);
    }
}

