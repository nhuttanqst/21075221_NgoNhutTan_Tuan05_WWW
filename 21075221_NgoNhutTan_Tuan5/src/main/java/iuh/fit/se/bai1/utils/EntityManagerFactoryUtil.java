package iuh.fit.se.bai1.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerFactoryUtil {
    private EntityManagerFactory entityManagerFactory;
    private EntityManager en;

    public EntityManagerFactoryUtil() {
        entityManagerFactory = Persistence.createEntityManagerFactory("QUANLYDIENTHOAI");
        en = entityManagerFactory.createEntityManager();
    }

    public EntityManager getEntityManager() {
        return en;
    }

    public void close() {
        en.close();
        entityManagerFactory.close();
    }
}
