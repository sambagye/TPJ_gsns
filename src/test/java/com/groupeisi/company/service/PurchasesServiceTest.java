package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProductDao;
import com.groupeisi.company.dao.PurchasesDao;
import com.groupeisi.company.dto.PurchasesDto;
import com.groupeisi.company.entities.Product;
import com.groupeisi.company.entities.Purchases;
import com.groupeisi.company.mapper.PurchasesMapper;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class PurchasesServiceTest {

    private PurchasesDao mockPurchasesDao;
    private ProductDao mockProductDao;
    private PurchasesService service;

    @Before
    public void setUp() {
        mockPurchasesDao = mock(PurchasesDao.class);
        mockProductDao = mock(ProductDao.class);
        service = new PurchasesService(mockPurchasesDao, mockProductDao, new PurchasesMapper());
    }

    @Test
    public void testGetAll_retourneListeConvertie() {
        Product product = new Product("P1", "Produit 1", 10.0);
        Purchases achat = new Purchases(1L, new Date(), 5.0, product);
        when(mockPurchasesDao.findAll()).thenReturn(Arrays.asList(achat));

        List<PurchasesDto> result = service.getAll();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getProductRef());
        assertEquals(5.0, result.get(0).getQuantity(), 0.001);
    }

    @Test
    public void testGetAll_listeVide() {
        when(mockPurchasesDao.findAll()).thenReturn(Collections.emptyList());

        List<PurchasesDto> result = service.getAll();

        assertTrue(result.isEmpty());
    }

    @Test
    public void testAdd_produitExiste_enregistreEtMetAJourStock() {
        Product product = new Product("P1", "Produit 1", 10.0);
        when(mockProductDao.findByRef("P1")).thenReturn(Optional.of(product));

        PurchasesDto dto = new PurchasesDto();
        dto.setProductRef("P1");
        dto.setQuantity(3.0);
        dto.setDateP(new Date());

        service.add(dto);

        verify(mockPurchasesDao).save(any(Purchases.class));
        // le stock doit avoir augmenté de 3
        verify(mockProductDao).save(argThat(p -> p.getStock() == 13.0));
    }

    @Test
    public void testAdd_produitInexistant_nEnregistrePas() {
        when(mockProductDao.findByRef("INCONNU")).thenReturn(Optional.empty());

        PurchasesDto dto = new PurchasesDto();
        dto.setProductRef("INCONNU");
        dto.setQuantity(2.0);

        service.add(dto);

        verify(mockPurchasesDao, never()).save(any());
    }
}
