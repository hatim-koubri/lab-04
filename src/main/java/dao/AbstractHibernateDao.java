package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

abstract class AbstractHibernateDao<T> implements IDao<T> {
    private final Class<T> entityClass;

    AbstractHibernateDao(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public boolean create(T object) {
        return inTransaction(session -> session.save(object));
    }

    @Override
    public boolean delete(T object) {
        return inTransaction(session -> session.delete(session.contains(object) ? object : session.merge(object)));
    }

    @Override
    public boolean update(T object) {
        return inTransaction(session -> session.merge(object));
    }

    @Override
    public T getById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(entityClass, id);
        }
    }

    @Override
    public List<T> getAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from " + entityClass.getSimpleName(), entityClass).list();
        }
    }

    private boolean inTransaction(SessionWork work) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            work.run(session);
            transaction.commit();
            return true;
        } catch (Exception exception) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            System.err.println("Erreur transactionnelle : " + exception.getMessage());
            return false;
        }
    }

    @FunctionalInterface
    private interface SessionWork {
        void run(Session session);
    }
}
