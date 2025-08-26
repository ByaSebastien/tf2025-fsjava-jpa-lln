package be.bstorm.dal.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.time.LocalDate;

@MappedSuperclass
@EqualsAndHashCode(of = {"id"})
public abstract class BaseEntity<TKey extends Number>{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private TKey id;

    private LocalDate createdAt;
    private LocalDate updatedAt;
    private boolean active;
}
