package com.groupeisi.company.service;

import com.groupeisi.company.dao.AchatsRepository;
import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.entities.Achats;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.mapper.AchatsMapper;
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
class AchatsServiceTest {

    @Mock
    private AchatsRepository achatsRepository;

    @Mock
    private ProduitsRepository produitsRepository;

    @Mock
    private AchatsMapper achatsMapper;

    @InjectMocks
    private AchatsService achatsService;

    @Test
    void testGetAll_retourneListeConvertie() {
        Produits produit = new Produits("P1", "Produit 1", 10.0);
        Achats achat = new Achats(1L, new Date(), 5.0, produit);
        AchatsDto dto = new AchatsDto();
        dto.setId(1L);
        dto.setProductRef("P1");
        dto.setQuantity(5.0);

        when(achatsRepository.findAll()).thenReturn(Arrays.asList(achat));
        when(achatsMapper.toDto(achat)).thenReturn(dto);

        List<AchatsDto> result = achatsService.getAll();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getProductRef());
    }

    @Test
    void testGetAll_listeVide() {
        when(achatsRepository.findAll()).thenReturn(Collections.emptyList());

        List<AchatsDto> result = achatsService.getAll();

        assertTrue(result.isEmpty());
    }

    @Test
    void testAdd_produitExiste_stockIncremente() {
        Produits produit = new Produits("P1", "Produit 1", 10.0);
        AchatsDto dto = new AchatsDto();
        dto.setProductRef("P1");
        dto.setQuantity(3.0);
        dto.setDateP(new Date());

        Achats achat = new Achats(0L, dto.getDateP(), 3.0, produit);

        when(produitsRepository.findById("P1")).thenReturn(Optional.of(produit));
        when(achatsMapper.toEntity(eq(dto), any(Produits.class))).thenReturn(achat);
        when(achatsRepository.save(achat)).thenReturn(achat);
        when(achatsMapper.toDto(achat)).thenReturn(dto);

        AchatsDto result = achatsService.add(dto);

        assertNotNull(result);
        // stock doit avoir augmenté de 3
        verify(produitsRepository).save(argThat(p -> p.getStock() == 13.0));
    }

    @Test
    void testAdd_produitInexistant_retourneNull() {
        when(produitsRepository.findById("INCONNU")).thenReturn(Optional.empty());

        AchatsDto dto = new AchatsDto();
        dto.setProductRef("INCONNU");
        dto.setQuantity(2.0);

        AchatsDto result = achatsService.add(dto);

        assertNull(result);
        verify(achatsRepository, never()).save(any());
    }
}
