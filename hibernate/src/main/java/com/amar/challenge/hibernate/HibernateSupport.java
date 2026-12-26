package com.amar.challenge.hibernate;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateSupport {
    private HibernateSupport() {}
    public static SessionFactory factory(Class<?> entity) {
        String url = System.getenv().getOrDefault("DB_URL","jdbc:h2:mem:hibernate_challenge;DB_CLOSE_DELAY=-1");
        boolean h2 = url.startsWith("jdbc:h2:");
        return new Configuration()
            .addAnnotatedClass(entity)
            .setProperty("hibernate.connection.url",url)
            .setProperty("hibernate.connection.driver_class",h2?"org.h2.Driver":"com.mysql.cj.jdbc.Driver")
            .setProperty("hibernate.connection.username",System.getenv().getOrDefault("DB_USER",h2?"sa":"root"))
            .setProperty("hibernate.connection.password",System.getenv().getOrDefault("DB_PASSWORD",""))
            .setProperty("hibernate.hbm2ddl.auto","update")
            .setProperty("hibernate.show_sql","true")
            .buildSessionFactory();
    }
}
