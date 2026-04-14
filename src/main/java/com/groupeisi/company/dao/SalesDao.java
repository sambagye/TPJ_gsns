package com.groupeisi.company.dao;

import com.groupeisi.company.entities.Sales;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;
import java.util.logging.Logger;

public class SalesDao {

    private static final Logger LOGGER = Logger.getLogger(SalesDao.class.getName());

    public List<Sales> findAll() {
        LOGGER.info("Fetching all sales");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Sales", Sales.class).getResultList();
        }
    }

    public void save(Sales sale) {
        LOGGER.info("Saving sale id=" + sale.getId());
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(sale);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
}

