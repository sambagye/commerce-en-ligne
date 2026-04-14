package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dao.VentesRepository;
import com.groupeisi.company.dto.VentesDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.entities.Ventes;
import com.groupeisi.company.mapper.VentesMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VentesServiceTest {

    @Mock
    private VentesRepository ventesRepository;

    @Mock
    private ProduitsRepository produitsRepository;

    @Mock
    private VentesMapper ventesMapper;

    @InjectMocks
    private VentesService ventesService;

    @Test
    void testGetAll_retourneListeConvertie() {
        Produits produit = new Produits("P1", "Produit 1", 10.0);
        Ventes vente = new Ventes(1L, new Date(), 4.0, produit);
        VentesDto dto = new VentesDto();
        dto.setId(1L);
        dto.setProductRef("P1");
        dto.setQuantity(4.0);

        when(ventesRepository.findAll()).thenReturn(Arrays.asList(vente));
        when(ventesMapper.toDto(vente)).thenReturn(dto);

        List<VentesDto> result = ventesService.getAll();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getProductRef());
    }

    @Test
    void testGetAll_listeVide() {
        when(ventesRepository.findAll()).thenReturn(Collections.emptyList());

        List<VentesDto> result = ventesService.getAll();

        assertTrue(result.isEmpty());
    }

    @Test
    void testAdd_stockSuffisant_stockDecremente() {
        Produits produit = new Produits("P1", "Produit 1", 10.0);
        VentesDto dto = new VentesDto();
        dto.setProductRef("P1");
        dto.setQuantity(4.0);
        dto.setDateP(new Date());

        Ventes vente = new Ventes(0L, dto.getDateP(), 4.0, produit);

        when(produitsRepository.findById("P1")).thenReturn(Optional.of(produit));
        when(ventesMapper.toEntity(eq(dto), any(Produits.class))).thenReturn(vente);
        when(ventesRepository.save(vente)).thenReturn(vente);
        when(ventesMapper.toDto(vente)).thenReturn(dto);

        VentesDto result = ventesService.add(dto);

        assertNotNull(result);
        // stock doit avoir diminué de 4
        verify(produitsRepository).save(argThat(p -> p.getStock() == 6.0));
    }

    @Test
    void testAdd_stockInsuffisant_retourneNull() {
        Produits produit = new Produits("P1", "Produit 1", 2.0);
        when(produitsRepository.findById("P1")).thenReturn(Optional.of(produit));

        VentesDto dto = new VentesDto();
        dto.setProductRef("P1");
        dto.setQuantity(5.0);

        VentesDto result = ventesService.add(dto);

        assertNull(result);
        verify(ventesRepository, never()).save(any());
    }

    @Test
    void testAdd_produitInexistant_retourneNull() {
        when(produitsRepository.findById("INCONNU")).thenReturn(Optional.empty());

        VentesDto dto = new VentesDto();
        dto.setProductRef("INCONNU");
        dto.setQuantity(1.0);

        VentesDto result = ventesService.add(dto);

        assertNull(result);
        verify(ventesRepository, never()).save(any());
    }
}
