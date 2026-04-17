package com.groupe.isi.ecommercemaven.mappers;

import com.groupe.isi.ecommercemaven.dto.ProduitsDto;
import com.groupe.isi.ecommercemaven.entities.Produits;
import com.groupe.isi.ecommercemaven.entities.Users;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class ProduitsMapper {
    public ProduitsDto toProduitsDto(Produits produits) {
        ProduitsDto produitsDto = new ProduitsDto();
        produitsDto.setRef(produits.getRef());
        produitsDto.setName(produits.getName());
        produitsDto.setStock(produits.getStock());
        produitsDto.setUser(new UsersMapper().toUsersDto(produits.getUser()));
        return produitsDto;
    }

    public Produits toProduitsEntity(ProduitsDto produitsDto) {
        Produits produits = new Produits();
        produits.setRef(produitsDto.getRef());
        produits.setName(produitsDto.getName());
        produits.setStock(produitsDto.getStock());

        Users user = new Users();
        user.setId(produitsDto.getUser().getId());
        produits.setUser(user);

        return produits;
    }

    public List<ProduitsDto> toProduitsDtoList(List<Produits> produitsList){
        List<ProduitsDto> produitsDtoList = new ArrayList<>();
        for (Produits produits : produitsList) {
            produitsDtoList.add(toProduitsDto(produits));
        }
        return produitsDtoList;
    }

    public List<Produits> toProduitsEntityList(List<ProduitsDto> produitsDtoList){
        List<Produits> produitsEntityList = new ArrayList<>();
        for (ProduitsDto produitsDto : produitsDtoList) {
            produitsEntityList.add(toProduitsEntity(produitsDto));
        }
        return produitsEntityList;
    }
}