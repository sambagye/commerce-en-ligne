package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.AchatsDto;
import com.groupeisi.company.entities.Achats;
import com.groupeisi.company.entities.Produits;
import org.springframework.stereotype.Component;

@Component
public class AchatsMapper {

    public AchatsDto toDto(Achats entity) {
        if (entity == null) return null;
        AchatsDto dto = new AchatsDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
        }
        return dto;
    }

    public Achats toEntity(AchatsDto dto, Produits product) {
        if (dto == null) return null;
        return new Achats(dto.getId(), dto.getDateP(), dto.getQuantity(), product);
    }
}
