package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.entities.Ventes;

import java.util.Date;
import java.util.List;

public class VentesRepository extends Repository<Ventes> implements IVentesRepository {

    public VentesRepository() {
        super(Ventes.class);
    }

    @Override

    public List<Ventes> findByDate(Date date){
        return List.of();



    }
}
