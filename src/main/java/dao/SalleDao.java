package dao;

import entities.Salle;

public class SalleDao extends AbstractHibernateDao<Salle> {
    public SalleDao() {
        super(Salle.class);
    }
}
