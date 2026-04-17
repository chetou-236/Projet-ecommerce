package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.entities.Achats;

import java.util.Date;
import java.util.List;

public interface IAchatsRepository extends  IRepository<Achats> {

    List<Achats> findByDate(Date date);

    List<Achats> findByProduitRef(String Ref);
}
