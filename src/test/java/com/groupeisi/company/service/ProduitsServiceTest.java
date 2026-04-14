package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.mapper.ProduitsMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProduitsServiceTest {

    @Mock
    private ProduitsRepository produitsRepository;

    @Mock
    private ProduitsMapper produitsMapper;

    @InjectMocks
    private ProduitsService produitsService;

    @Test
    void testGetAllProduits_retourneListeConvertie() {
        Produits p1 = new Produits("P1", "Produit 1", 10.0);
        ProduitsDto dto1 = new ProduitsDto();
        dto1.setRef("P1");
        dto1.setName("Produit 1");
        dto1.setStock(10.0);

        when(produitsRepository.findAll()).thenReturn(Arrays.asList(p1));
        when(produitsMapper.toDto(p1)).thenReturn(dto1);

        List<ProduitsDto> result = produitsService.getAllProduits();

        assertEquals(1, result.size());
        assertEquals("P1", result.get(0).getRef());
    }

    @Test
    void testGetAllProduits_listeVide() {
        when(produitsRepository.findAll()).thenReturn(Collections.emptyList());

        List<ProduitsDto> result = produitsService.getAllProduits();

        assertTrue(result.isEmpty());
    }

    @Test
    void testAddProduit_appelleRepositorySave() {
        ProduitsDto dto = new ProduitsDto();
        dto.setRef("P2");
        dto.setName("Produit 2");
        dto.setStock(5.0);

        Produits entity = new Produits("P2", "Produit 2", 5.0);

        when(produitsMapper.toEntity(dto)).thenReturn(entity);
        when(produitsRepository.save(entity)).thenReturn(entity);
        when(produitsMapper.toDto(entity)).thenReturn(dto);

        ProduitsDto result = produitsService.addProduit(dto);

        assertNotNull(result);
        assertEquals("P2", result.getRef());
        verify(produitsRepository).save(entity);
    }
}
