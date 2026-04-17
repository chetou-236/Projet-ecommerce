package com.groupe.isi.ecommercemaven.mappers;

import com.groupe.isi.ecommercemaven.dto.AchatsDto;
import com.groupe.isi.ecommercemaven.entities.Achats;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class AchatsMapper {
    public AchatsDto toAchatsDto(Achats achats) {
        if (achats == null) return null;

        AchatsDto dto = new AchatsDto();
        dto.setId(achats.getId());
        dto.setDateP(achats.getDateP());
        dto.setQuantity(achats.getQuantity());
        dto.setProduct(new ProduitsMapper().toProduitsDto(achats.getProduct()));
        return dto;
    }

    public Achats toAchatsEntity(AchatsDto dto) {
        if (dto == null) return null;

        Achats achats = new Achats();
        achats.setId(dto.getId());
        achats.setDateP(dto.getDateP());
        achats.setQuantity(dto.getQuantity());
        achats.setProduct(new ProduitsMapper().toProduitsEntity(dto.getProduct()));
        return achats;
    }

    public List<AchatsDto> toAchatsDtoList(List<Achats>achatsList){
        List<AchatsDto> achatsDtoList = new ArrayList<>();
        for (Achats achats : achatsList) {
            achatsDtoList.add(toAchatsDto(achats));
        }
        return achatsDtoList;
    }

    public List<Achats>toAchatsEntityList(List<AchatsDto> achatsDtoList){
        List<Achats> achatsList = new ArrayList<>();
        for (AchatsDto achats : achatsDtoList) {
            achatsList.add(toAchatsEntity(achats));
        }
        return achatsList;
    }

}
