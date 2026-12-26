package services;

import dao.IDao;
import entities.Salle;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SalleServiceTest {
    @Test
    void delegatesCrudOperationsToDao() {
        FakeSalleDao dao = new FakeSalleDao();
        SalleService service = new SalleService(dao);
        Salle salle = new Salle("S2", "Salle Réseau");

        assertTrue(service.create(salle));
        assertEquals(salle, service.getById(42));
        assertEquals(Collections.singletonList(salle), service.getAll());
        assertTrue(service.update(salle));
        assertTrue(service.delete(salle));
        assertFalse(dao.deleted == null);
    }

    private static class FakeSalleDao implements IDao<Salle> {
        private Salle stored;
        private Salle deleted;

        @Override public boolean create(Salle object) { stored = object; return true; }
        @Override public boolean delete(Salle object) { deleted = object; return true; }
        @Override public boolean update(Salle object) { stored = object; return true; }
        @Override public Salle getById(int id) { return stored; }
        @Override public List<Salle> getAll() { return stored == null ? Collections.emptyList() : Collections.singletonList(stored); }
    }
}
