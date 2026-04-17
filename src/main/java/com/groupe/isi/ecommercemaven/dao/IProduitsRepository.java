package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.entities.Produits;

public interface IProduitsRepository extends IRepository<Produits>{
    Produits findByName(String name);
}
