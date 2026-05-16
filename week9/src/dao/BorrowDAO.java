package dao;

import config.JPAUtil;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import models.Borrow;


public class BorrowDAO {

   
    public List<Borrow> findAll() {
        List<Borrow> list = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Borrow> query =
                em.createQuery("SELECT b FROM Borrow b", Borrow.class);
            list = query.getResultList();
        } catch (Exception ex) {
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return list;
    }

    // ─── INSERT 

    public boolean insertOne(Borrow b) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(b);   // JPA equivalent of INSERT INTO borrow ...
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return false;
    }

    // ─── UPDATE 

   
    public boolean updateOne(Borrow b) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            // merge() finds the record by PK and applies changes
            em.merge(b);
            tx.commit();
            return true;
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return false;
    }

    // ─── DELETE ──────────────────────────────────────────────────

    public boolean deleteOne(Borrow b) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            // find() loads a managed entity so remove() can delete it
            Borrow managed = em.find(Borrow.class, b.getBorrowId());
            if (managed != null) {
                em.remove(managed);
                tx.commit();
                return true;
            }
            tx.rollback();
        } catch (Exception ex) {
            if (tx.isActive()) tx.rollback();
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return false;
    }

    // ─── FIND BORROWED (not returned yet) ───────────────────────

   
    public List<Borrow> findBorrowed() {
        List<Borrow> list = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Borrow> query =
                em.createQuery("SELECT b FROM Borrow b WHERE b.status = false", Borrow.class);
            list = query.getResultList();
        } catch (Exception ex) {
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return list;
    }

    // ─── FIND BY BOOK ID AND STUDENT ID ─────────────────────────

 
    public List<Borrow> findByIds(Integer bookId, Integer studentId) {
        List<Borrow> list = new ArrayList<>();
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Borrow> query = em.createQuery(
                "SELECT b FROM Borrow b WHERE b.bookId = :bookId AND b.studentId = :studentId",
                Borrow.class
            );
            query.setParameter("bookId",    bookId);
            query.setParameter("studentId", studentId);
            list = query.getResultList();
        } catch (Exception ex) {
            System.getLogger(BorrowDAO.class.getName())
                  .log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            em.close();
        }
        return list;
    }
}