package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.config.HibernateUtil;
import com.groupe.isi.ecommercemaven.entities.Produits;
import org.hibernate.Session;
import org.hibernate.query.Query;


public class ProduitsRepository extends Repository<Produits> implements IProduitsRepository{

    public ProduitsRepository() {
        super(Produits.class);
    }

    @Override

    public Produits findByName(String name) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Query<Produits> query = session.createQuery("from Produits where name = :name", Produits.class);
            query.setParameter("name", name);
            return query.getSingleResult();
        }
    }
}
