package com.groupeisi.company.mapper;

import com.groupeisi.company.dto.VentesDto;
import com.groupeisi.company.entities.Produits;
import com.groupeisi.company.entities.Ventes;
import org.springframework.stereotype.Component;

@Component
public class VentesMapper {

    public VentesDto toDto(Ventes entity) {
        if (entity == null) return null;
        VentesDto dto = new VentesDto();
        dto.setId(entity.getId());
        dto.setDateP(entity.getDateP());
        dto.setQuantity(entity.getQuantity());
        if (entity.getProduct() != null) {
            dto.setProductRef(entity.getProduct().getRef());
        }
        return dto;
    }

    public Ventes toEntity(VentesDto dto, Produits product) {
        if (dto == null) return null;
        return new Ventes(dto.getId(), dto.getDateP(), dto.getQuantity(), product);
    }
}
