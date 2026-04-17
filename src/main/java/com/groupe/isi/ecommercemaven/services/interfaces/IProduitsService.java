package com.groupe.isi.ecommercemaven.services.interfaces;

import com.groupe.isi.ecommercemaven.dto.ProduitsDto;

import java.util.List;

public interface IProduitsService {

    ProduitsDto createProduits(ProduitsDto produitsDto);

    ProduitsDto updateProduits(ProduitsDto produitsDto);

    boolean deleteProduits(String ref);

    ProduitsDto findProduitsByRef(String ref);

    List<ProduitsDto> getAllProduits();
}
