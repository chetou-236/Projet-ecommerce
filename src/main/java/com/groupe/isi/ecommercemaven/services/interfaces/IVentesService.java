package com.groupe.isi.ecommercemaven.services.interfaces;

import com.groupe.isi.ecommercemaven.dto.VentesDto;

import java.util.List;

public interface IVentesService {
    VentesDto createVentes(VentesDto ventesDto);

    VentesDto updateVentes(VentesDto ventesDto);

    boolean deleteVentes(Long id);

    VentesDto findVentesById(Long id);

    List<VentesDto> getAllVentes();
}
