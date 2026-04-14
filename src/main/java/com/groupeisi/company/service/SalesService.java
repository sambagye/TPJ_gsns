package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.SalesDao;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;
import com.groupeisi.company.mapper.SalesMapper;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class SalesService {

    private static final Logger LOGGER = Logger.getLogger(SalesService.class.getName());

    private final SalesDao salesDao;
    private final ProductDao productDao;
    private final SalesMapper salesMapper;

    public SalesService() {
        this.salesDao = new SalesDao();
        this.productDao = new ProductDao();
        this.salesMapper = new SalesMapper();
    }

    // Constructeur pour les tests unitaires (injection de dépendances)
    SalesService(SalesDao salesDao, ProductDao productDao, SalesMapper salesMapper) {
        this.salesDao = salesDao;
        this.productDao = productDao;
        this.salesMapper = salesMapper;
    }

    public List<SalesDto> getAll() {
        LOGGER.info("Service - getAll sales");
        return salesDao.findAll().stream()
                .map(salesMapper::toDto)
                .collect(Collectors.toList());
    }

    public void add(SalesDto dto) {
        LOGGER.info("Service - add sale for product=" + dto.getProductRef());
        Optional<Product> productOpt = productDao.findByRef(dto.getProductRef());

        if (!productOpt.isPresent()) {
            LOGGER.warning("Product not found for sale: " + dto.getProductRef());
            return;
        }

        if (dto.getDateP() == null) {
            dto.setDateP(new Date());
        }

        Product product = productOpt.get();
        if (product.getStock() < dto.getQuantity()) {
            LOGGER.warning("Not enough stock for sale. Available=" + product.getStock() + " requested=" + dto.getQuantity());
            return;
        }

        Sales sale = salesMapper.toEntity(dto, product);
        salesDao.save(sale);

        // update product stock (decrease)
        product.setStock(product.getStock() - dto.getQuantity());
        productDao.save(product);
    }
}

