package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dto.ProductDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.mapper.ProductMapper;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class ProductServiceTest {

    private ProductDao mockDao;
    private ProductService service;

    @Before
    public void setUp() {
        mockDao = mock(ProductDao.class);
        service = new ProductService(mockDao, new ProductMapper());
    }

    @Test
    public void testGetAllProducts_retourneListeConvertie() {
        when(mockDao.findAll()).thenReturn(Arrays.asList(
                new Product("P1", "Produit 1", 10.0),
                new Product("P2", "Produit 2", 5.0)
        ));

        List<ProductDto> result = service.getAllProducts();

        assertEquals(2, result.size());
        assertEquals("P1", result.get(0).getRef());
        assertEquals("Produit 1", result.get(0).getName());
        assertEquals(10.0, result.get(0).getStock(), 0.001);
    }

    @Test
    public void testGetAllProducts_listeVide() {
        when(mockDao.findAll()).thenReturn(Collections.emptyList());

        List<ProductDto> result = service.getAllProducts();

        assertTrue(result.isEmpty());
    }

    @Test
    public void testAddProduct_appelleSave() {
        ProductDto dto = new ProductDto();
        dto.setRef("P3");
        dto.setName("Produit 3");
        dto.setStock(20.0);

        service.addProduct(dto);

        verify(mockDao).save(any(Product.class));
    }
}
