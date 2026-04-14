package com.groupeisi.company.service;

import com.groupeisi.company.dao.AchatsRepository;
import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.mapper.AchatsMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class AchatsService {

    private static final Logger LOGGER = Logger.getLogger(AchatsService.class.getName());

    private final AchatsRepository achatsRepository;
    private final ProduitsRepository produitsRepository;
    private final AchatsMapper achatsMapper;

    public AchatsService(AchatsRepository achatsRepository,
                         ProduitsRepository produitsRepository,
                         AchatsMapper achatsMapper) {
        this.achatsRepository = achatsRepository;
        this.produitsRepository = produitsRepository;
        this.achatsMapper = achatsMapper;
    }

    public List<AchatsDto> getAll() {
        LOGGER.info("Service - getAll achats");
        return achatsRepository.findAll().stream()
                .map(achatsMapper::toDto)
                .collect(Collectors.toList());
    }

    public AchatsDto add(AchatsDto dto) {
        LOGGER.info("Service - add achat pour produit=" + dto.getProductRef());
        Optional<Produits> produitOpt = produitsRepository.findById(dto.getProductRef());

        if (!produitOpt.isPresent()) {
            LOGGER.warning("Produit introuvable : " + dto.getProductRef());
            return null;
        }

        if (dto.getDateP() == null) {
            dto.setDateP(new Date());
        }

        Produits produit = produitOpt.get();
        produit.setStock(produit.getStock() + dto.getQuantity());
        produitsRepository.save(produit);

        return achatsMapper.toDto(
                achatsRepository.save(achatsMapper.toEntity(dto, produit))
        );
    }
}
