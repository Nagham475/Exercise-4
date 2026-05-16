package dao;

import config.JPAUtil;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import models.Student;

/**
 * StudentDAO – uses JPA instead of raw JDBC.
 */
public class StudentDAO {

    /**
     * Returns a list of all student IDs from the "students" table.
     * Used to populate the studentsCombobox in the UI.
     */
    public List<Integer> getAllStudentsids() {
        List<Integer> ids = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            // JPQL query: select only the studentId field from Student entities
            TypedQuery<Integer> query =
                em.createQuery("SELECT s.studentId FROM Student s", Integer.class);
            ids = query.getResultList();
        } catch (Exception ex) {
            System.getLogger(StudentDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return ids;
    }
}