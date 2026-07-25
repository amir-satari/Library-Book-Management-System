package ir.maktabsharif.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConnection {

    public static final EntityManagerFactory ENTITY_MANAGER_FACTORY = Persistence.createEntityManagerFactory("Library Book Management System");

    public static EntityManager createEntityManager(){
        return ENTITY_MANAGER_FACTORY.createEntityManager();
    }

    public static void close(){
        if (ENTITY_MANAGER_FACTORY.isOpen()){
            ENTITY_MANAGER_FACTORY.close();
        }
    }
}
