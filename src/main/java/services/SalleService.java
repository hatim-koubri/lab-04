package services;

import dao.IDao;
import dao.SalleDao;
import entities.Salle;

import java.util.List;

public class SalleService implements IDao<Salle> {
    private final IDao<Salle> dao;

    public SalleService() { this(new SalleDao()); }
    public SalleService(IDao<Salle> dao) { this.dao = dao; }

    @Override public boolean create(Salle object) { return dao.create(object); }
    @Override public boolean delete(Salle object) { return dao.delete(object); }
    @Override public boolean update(Salle object) { return dao.update(object); }
    @Override public Salle getById(int id) { return dao.getById(id); }
    @Override public List<Salle> getAll() { return dao.getAll(); }
}
