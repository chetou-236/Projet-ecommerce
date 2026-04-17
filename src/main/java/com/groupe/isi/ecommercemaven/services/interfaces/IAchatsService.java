package com.groupe.isi.ecommercemaven.services.interfaces;

import com.groupe.isi.ecommercemaven.dto.AchatsDto;

import java.util.List;

public interface IAchatsService {
    AchatsDto createAchats(AchatsDto achatsDto);

    AchatsDto updateAchats(AchatsDto achatsDto);

    boolean deleteAchats(Long id);

    AchatsDto findAchatsById(Long id);

    List<AchatsDto> getAllAchats();
}
