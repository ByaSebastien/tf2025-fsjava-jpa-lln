package be.bstorm.dal.repositories;

import be.bstorm.dal.entities.AvionEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Optional;

public class AvionRepository {

    private EntityManagerFactory emf;

    public AvionRepository() {
        this.emf =  Persistence.createEntityManagerFactory("tfjpa");
    }

    public Optional<AvionEntity> findById(Long id) {

        try (EntityManager em = emf.createEntityManager()) {
            return Optional.ofNullable(em.find(AvionEntity.class, id));
        }
    }

    public List<AvionEntity> findAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                    "select a from Avion a join fetch a.owner", AvionEntity.class)
                    .getResultList();
        }
    }

    public AvionEntity save(AvionEntity avionEntity) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(avionEntity);
            em.getTransaction().commit();
            return avionEntity;
        }
    }

    public AvionEntity merge(AvionEntity avionEntity) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.merge(avionEntity);
            em.getTransaction().commit();
            return avionEntity;
        }
    }

    public AvionEntity remove(AvionEntity avionEntity) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            AvionEntity avion = em.merge(avionEntity);
            em.remove(avion);
            em.getTransaction().commit();
            return avionEntity;
        }
    }
}
