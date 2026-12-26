package dao;

import entities.Machine;
import org.hibernate.Session;
import util.HibernateUtil;

import java.util.List;

public class MachineDao extends AbstractHibernateDao<Machine> {
    public MachineDao() {
        super(Machine.class);
    }

    public List<Machine> findByMarque(String marque) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Machine m where m.marque = :marque", Machine.class)
                    .setParameter("marque", marque)
                    .list();
        }
    }
}
