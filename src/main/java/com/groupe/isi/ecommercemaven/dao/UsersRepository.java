package com.groupe.isi.ecommercemaven.dao;

import com.groupe.isi.ecommercemaven.config.HibernateUtil;
import com.groupe.isi.ecommercemaven.entities.Users;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class UsersRepository extends Repository<Users> implements IUsersRepository {

    public UsersRepository() {
        super(Users.class);
    }

    @Override
    public Users findByEmail(String email) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Users> query = session.createQuery(
                    "from Users where email = :email", Users.class
            );
            query.setParameter("email", email);
            return query.uniqueResult();
        }
    }
}

