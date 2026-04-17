package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.entities.Ventes;

import java.util.Date;
import java.util.List;

public interface IVentesRepository extends IRepository<Ventes> {
    List<Ventes> findByDate(Date date);
}
