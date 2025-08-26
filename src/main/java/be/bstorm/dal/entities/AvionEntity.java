package be.bstorm.dal.entities;

import be.bstorm.dal.entities.avion.AvionTypeEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity(name = "Avion")
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"c_avion_imma"}, name = "UK_Avion_imma")
        }
)
@Getter
@Setter
@ToString
@EqualsAndHashCode(of = {"imma"})
public class AvionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "c_avion_id")
    private Long id;
    @Column(name= "c_avion_imma", nullable = false)
    private String imma;
    @Column(name= "c_avion_date_achat", nullable = false)
    private LocalDate dateAchat;

//    @Enumerated(EnumType.STRING)
//    @ElementCollection
//    private List<AvionType> type;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private FiscalEntity owner;
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private AvionTypeEntity type;
}
