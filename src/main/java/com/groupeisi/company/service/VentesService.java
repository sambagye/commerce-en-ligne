package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dao.VentesRepository;
import com.groupeisi.company.dto.VentesDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.mapper.VentesMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class VentesService {

    private static final Logger LOGGER = Logger.getLogger(VentesService.class.getName());

    private final VentesRepository ventesRepository;
    private final ProduitsRepository produitsRepository;
    private final VentesMapper ventesMapper;

    public VentesService(VentesRepository ventesRepository,
                         ProduitsRepository produitsRepository,
                         VentesMapper ventesMapper) {
        this.ventesRepository = ventesRepository;
        this.produitsRepository = produitsRepository;
        this.ventesMapper = ventesMapper;
    }

    public List<VentesDto> getAll() {
        LOGGER.info("Service - getAll ventes");
        return ventesRepository.findAll().stream()
                .map(ventesMapper::toDto)
                .collect(Collectors.toList());
    }

    public VentesDto add(VentesDto dto) {
        LOGGER.info("Service - add vente pour produit=" + dto.getProductRef());
        Optional<Produits> produitOpt = produitsRepository.findById(dto.getProductRef());

        if (!produitOpt.isPresent()) {
            LOGGER.warning("Produit introuvable : " + dto.getProductRef());
            return null;
        }

        Produits produit = produitOpt.get();

        if (produit.getStock() < dto.getQuantity()) {
            LOGGER.warning("Stock insuffisant. Disponible=" + produit.getStock() + " demandé=" + dto.getQuantity());
            return null;
        }

        if (dto.getDateP() == null) {
            dto.setDateP(new Date());
        }

        produit.setStock(produit.getStock() - dto.getQuantity());
        produitsRepository.save(produit);

        return ventesMapper.toDto(
                ventesRepository.save(ventesMapper.toEntity(dto, produit))
        );
    }
}
