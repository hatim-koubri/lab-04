package services;

import dao.IDao;
import dao.MachineDao;
import entities.Machine;

import java.util.List;

public class MachineService implements IDao<Machine> {
    private final MachineDao dao;

    public MachineService() { this(new MachineDao()); }
    public MachineService(MachineDao dao) { this.dao = dao; }

    @Override public boolean create(Machine object) { return dao.create(object); }
    @Override public boolean delete(Machine object) { return dao.delete(object); }
    @Override public boolean update(Machine object) { return dao.update(object); }
    @Override public Machine getById(int id) { return dao.getById(id); }
    @Override public List<Machine> getAll() { return dao.getAll(); }
    public List<Machine> findByMarque(String marque) { return dao.findByMarque(marque); }
}
