package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Purchases;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.logging.Logger;

public class PurchasesDao {

    private static final Logger LOGGER = Logger.getLogger(PurchasesDao.class.getName());

    public List<Purchases> findAll() {
        LOGGER.info("Fetching all purchases");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Purchases", Purchases.class).getResultList();
        }
    }

    public void save(Purchases purchase) {
        LOGGER.info("Saving purchase id=" + purchase.getId());
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(purchase);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
}

