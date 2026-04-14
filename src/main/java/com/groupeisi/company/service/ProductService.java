package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.mapper.ProductMapper;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class ProductService {

    private static final Logger LOGGER = Logger.getLogger(ProductService.class.getName());

    private final ProductDao productDao;
    private final ProductMapper productMapper;

    public ProductService() {
        this.productDao = new ProductDao();
        this.productMapper = new ProductMapper();
    }

    // Constructeur pour les tests unitaires (injection de dépendances)
    ProductService(ProductDao productDao, ProductMapper productMapper) {
        this.productDao = productDao;
        this.productMapper = productMapper;
    }

    public List<ProductDto> getAllProducts() {
        LOGGER.info("Service - getAllProducts");
        return productDao.findAll().stream()
                .map(productMapper::toDto)
                .collect(Collectors.toList());
    }

    public void addProduct(ProductDto dto) {
        LOGGER.info("Service - addProduct ref=" + dto.getRef());
        Product product = productMapper.toEntity(dto);
        productDao.save(product);
    }
}

