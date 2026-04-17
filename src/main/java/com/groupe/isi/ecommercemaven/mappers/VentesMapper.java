package com.groupe.isi.ecommercemaven.mappers;

import com.groupe.isi.ecommercemaven.dto.VentesDto;
import com.groupe.isi.ecommercemaven.entities.Ventes;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VentesMapper {

    private final ProduitsMapper produitsMapper;

    public VentesMapper(ProduitsMapper produitsMapper) {
        this.produitsMapper = produitsMapper;
    }

    public VentesDto toVentesDto(Ventes v) {
        if (v == null) return null;

        VentesDto dto = new VentesDto();
        dto.setId(v.getId());
        dto.setDateP(v.getDateP());
        dto.setQuantity(v.getQuantity());

        if (v.getProduct() != null) {
            dto.setProduct(produitsMapper.toProduitsDto(v.getProduct()));
        }

        return dto;
    }

    public Ventes toVentesEntity(VentesDto dto) {
        if (dto == null) return null;

        Ventes v = new Ventes();
        v.setId(dto.getId());
        v.setDateP(dto.getDateP());
        v.setQuantity(dto.getQuantity());

        if (dto.getProduct() != null) {
            v.setProduct(produitsMapper.toProduitsEntity(dto.getProduct()));
        }

        return v;
    }

    public List<VentesDto> toVentesDtoList(List<Ventes> list) {
        List<VentesDto> result = new ArrayList<>();
        for (Ventes v : list) {
            result.add(toVentesDto(v));
        }
        return result;
    }

    public List<Ventes> toVentesEntityList(List<VentesDto> list) {
        List<Ventes> result = new ArrayList<>();
        for (VentesDto dto : list) {
            result.add(toVentesEntity(dto));
        }
        return result;
    }
}

