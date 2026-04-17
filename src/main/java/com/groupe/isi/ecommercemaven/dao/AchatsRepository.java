package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.config.HibernateUtil;
import com.groupe.isi.ecommercemaven.entities.Achats;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class AchatsRepository extends Repository<Achats> implements IAchatsRepository {

    public AchatsRepository() {
        super(Achats.class);
    }

    @Override

    public List<Achats> findByDate(Date date){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Query<Achats> query = session.createQuery(
                    "FROM Achats a WHERE a.dateP = :date", Achats.class
            );
            query.setParameter("date", date);

            return query.getResultList();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override

    public List<Achats> findByProduitRef(String Ref) {
        return List.of();
    }
}
