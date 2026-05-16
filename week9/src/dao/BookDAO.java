package dao;

import config.JPAUtil;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import models.Book;

/**
 * BookDAO – uses JPA instead of raw JDBC.
 */
public class BookDAO {

    /**
     * Returns a list of all book IDs from the "books" table.
     * Used to populate the booksCombobox in the UI.
     */
    public List<Integer> getAllbooksids() {
        List<Integer> ids = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // JPQL query: select only the bookId field from Book entities
            TypedQuery<Integer> query =
                em.createQuery("SELECT b.bookId FROM Book b", Integer.class);
            ids = query.getResultList();
        } catch (Exception ex) {
            System.getLogger(BookDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return ids;
    }
}