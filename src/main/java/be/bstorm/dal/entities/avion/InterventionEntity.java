package be.bstorm.dal.entities.avion;

import be.bstorm.dal.entities.AvionEntity;
import be.bstorm.dal.entities.fiscal.MecanicienEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@Entity(name = "Intervention")
public class InterventionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String description;
    @Column(nullable = false)
    private LocalDate date;
    @Column(nullable = false)
    private long time;
    @ManyToOne
    private MecanicienEntity verificateur;
    @ManyToOne
    private MecanicienEntity reparateur;
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private AvionEntity avion;
}
