package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.ProduitsDto;
import com.groupeisi.company.entities.Produits;
import org.springframework.stereotype.Component;

@Component
public class ProduitsMapper {

    public ProduitsDto toDto(Produits entity) {
        if (entity == null) return null;
        ProduitsDto dto = new ProduitsDto();
        dto.setRef(entity.getRef());
        dto.setName(entity.getName());
        dto.setStock(entity.getStock());
        return dto;
    }

    public Produits toEntity(ProduitsDto dto) {
        if (dto == null) return null;
        return new Produits(dto.getRef(), dto.getName(), dto.getStock());
    }
}
