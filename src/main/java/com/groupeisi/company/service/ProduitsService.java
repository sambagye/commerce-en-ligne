package com.groupeisi.company.service;

import com.groupeisi.company.dao.ProduitsRepository;
import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.mapper.ProduitsMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class ProduitsService {

    private static final Logger LOGGER = Logger.getLogger(ProduitsService.class.getName());

    private final ProduitsRepository produitsRepository;
    private final ProduitsMapper produitsMapper;

    public ProduitsService(ProduitsRepository produitsRepository, ProduitsMapper produitsMapper) {
        this.produitsRepository = produitsRepository;
        this.produitsMapper = produitsMapper;
    }

    public List<ProduitsDto> getAllProduits() {
        LOGGER.info("Service - getAllProduits");
        return produitsRepository.findAll().stream()
                .map(produitsMapper::toDto)
                .collect(Collectors.toList());
    }

    public ProduitsDto addProduit(ProduitsDto dto) {
        LOGGER.info("Service - addProduit ref=" + dto.getRef());
        return produitsMapper.toDto(
                produitsRepository.save(produitsMapper.toEntity(dto))
        );
    }
}
