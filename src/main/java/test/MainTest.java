package test;

import entities.Machine;
import entities.Salle;
import services.MachineService;
import services.SalleService;
import util.HibernateUtil;

public class MainTest {
    public static void main(String[] args) {
        try {
            SalleService salles = new SalleService();
            MachineService machines = new MachineService();

            Salle salle = new Salle("S1", "Salle Informatique");
            if (!salles.create(salle)) {
                throw new IllegalStateException("La création de la salle a échoué.");
            }

            Machine machine = new Machine("M-101", "Dell");
            machine.setSalle(salle);
            if (!machines.create(machine)) {
                throw new IllegalStateException("La création de la machine a échoué.");
            }

            System.out.println("Données insérées avec succès !");
            System.out.println("Salles : " + salles.getAll());
            System.out.println("Machines Dell : " + machines.findByMarque("Dell"));
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
