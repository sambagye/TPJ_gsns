package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.SalesDao;
import com.groupeisi.company.dto.SalesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Sales;
import com.groupeisi.company.mapper.SalesMapper;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class SalesServiceTest {

    private SalesDao mockSalesDao;
    private ProductDao mockProductDao;
    private SalesService service;

    @Before
    public void setUp() {
        mockSalesDao = mock(SalesDao.class);
        mockProductDao = mock(ProductDao.class);
        service = new SalesService(mockSalesDao, mockProductDao, new SalesMapper());
    }

    @Test
    public void testGetAll_retourneListeConvertie() {
        Product product = new Product("P1", "Produit 1", 10.0);
        Sales vente = new Sales(1L, new Date(), 4.0, product);
        when(mockSalesDao.findAll()).thenReturn(Arrays.asList(vente));

        List<SalesDto> result = service.getAll();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getProductRef());
        assertEquals(4.0, result.get(0).getQuantity(), 0.001);
    }

    @Test
    public void testGetAll_listeVide() {
        when(mockSalesDao.findAll()).thenReturn(Collections.emptyList());

        List<SalesDto> result = service.getAll();

        assertTrue(result.isEmpty());
    }

    @Test
    public void testAdd_stockSuffisant_enregistreEtDecrementeStock() {
        Product product = new Product("P1", "Produit 1", 10.0);
        when(mockProductDao.findByRef("P1")).thenReturn(Optional.of(product));

        SalesDto dto = new SalesDto();
        dto.setProductRef("P1");
        dto.setQuantity(4.0);
        dto.setDateP(new Date());

        service.add(dto);

        verify(mockSalesDao).save(any(Sales.class));
        // le stock doit avoir diminué de 4
        verify(mockProductDao).save(argThat(p -> p.getStock() == 6.0));
    }

    @Test
    public void testAdd_stockInsuffisant_nEnregistrePas() {
        Product product = new Product("P1", "Produit 1", 2.0);
        when(mockProductDao.findByRef("P1")).thenReturn(Optional.of(product));

        SalesDto dto = new SalesDto();
        dto.setProductRef("P1");
        dto.setQuantity(5.0); // supérieur au stock disponible (2.0)

        service.add(dto);

        verify(mockSalesDao, never()).save(any());
    }

    @Test
    public void testAdd_produitInexistant_nEnregistrePas() {
        when(mockProductDao.findByRef("INCONNU")).thenReturn(Optional.empty());

        SalesDto dto = new SalesDto();
        dto.setProductRef("INCONNU");
        dto.setQuantity(1.0);

        service.add(dto);

        verify(mockSalesDao, never()).save(any());
    }
}
