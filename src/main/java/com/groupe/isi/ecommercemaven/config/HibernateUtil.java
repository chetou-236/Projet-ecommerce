package com.groupe.isi.ecommercemaven.config;

import com.groupe.isi.ecommercemaven.entities.*;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HibernateUtil {

    private static SessionFactory sessionFactory;
    private static final Logger LOGGER = LoggerFactory.getLogger(HibernateUtil.class);

    private HibernateUtil() {}

    public static SessionFactory getSessionFactory() {

        if (sessionFactory == null) {
            try {

                Configuration configuration = new Configuration();

                configuration.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");

                // 🔥 CONFIG DB (DEV par défaut)
                configuration.setProperty("hibernate.connection.url",
                        "jdbc:mysql://localhost:3306/ecommercedb?useSSL=false&serverTimezone=UTC");

                configuration.setProperty("hibernate.connection.user", "user");
                configuration.setProperty("hibernate.connection.password", "passer123@");

                configuration.setProperty("hibernate.dialect",
                        "org.hibernate.dialect.MySQL8Dialect");

                configuration.setProperty("hibernate.hbm2ddl.auto", "update");
                configuration.setProperty("hibernate.show_sql", "true");

                // 🔥 ENTITIES
                configuration.addAnnotatedClass(Produits.class);
                configuration.addAnnotatedClass(Achats.class);
                configuration.addAnnotatedClass(Ventes.class);
                configuration.addAnnotatedClass(Users.class);

                ServiceRegistry serviceRegistry =
                        new StandardServiceRegistryBuilder()
                                .applySettings(configuration.getProperties())
                                .build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);

                LOGGER.info("Hibernate démarré avec succès");

            } catch (Exception e) {
                e.printStackTrace(); // 🔥 OBLIGATOIRE
                throw new RuntimeException(e);
            }
        }

        return sessionFactory;
    }
}
