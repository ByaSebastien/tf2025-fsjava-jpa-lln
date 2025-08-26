package be.bstorm.dal.entities.avion;

import be.bstorm.dal.entities.fiscal.MecanicienEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@EqualsAndHashCode(of = {"constructeur", "model"})
@Entity(name = "AvionType")
public class AvionTypeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String constructeur;
    @Column(nullable = false)
    private String model;
    @Column(nullable = false)
    private int moteurPuiss;
    @Column(nullable = false)
    private int nbPassagers;

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private Set<MecanicienEntity> mecaniciens =  new HashSet<>();
}
