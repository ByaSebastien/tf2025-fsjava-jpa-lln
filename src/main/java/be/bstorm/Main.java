package be.bstorm;

import be.bstorm.dal.entities.AvionEntity;
import be.bstorm.dal.entities.TransactionEntity;
import be.bstorm.dal.repositories.AvionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {
    public static void main(String[] args) {
//        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tfjpa");
//        EntityManager em = emf.createEntityManager();

//        PersonEntity person = new PersonEntity();
//        person.setFirstname("Flavien");
//        person.setLastname("Bstorm");

        AvionRepository avionRepository = new AvionRepository();

        AvionEntity avionEntity = avionRepository.findById(1L).orElse(null);
        List<AvionEntity> avionEntities = avionRepository.findAll();

        avionEntities.forEach(System.out::println);

//        em.close();
//        emf.close();
    }
}