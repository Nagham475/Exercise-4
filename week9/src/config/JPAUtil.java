package config;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


public class JPAUtil {

    private static final String PERSISTENCE_UNIT = "LibraryPU";
    private static EntityManagerFactory emf;

    // Private constructor – utility class
    private JPAUtil() {}

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null || !emf.isOpen()) {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        return emf;
    }

   
    public static EntityManager getEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

   
    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}