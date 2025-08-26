package be.bstorm.dal.entities.fiscal;

import be.bstorm.dal.entities.FiscalEntity;
import be.bstorm.dal.entities.avion.AvionTypeEntity;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity(name = "Pilot")
@EqualsAndHashCode(callSuper = true, of= {"brevet"})
@ToString(callSuper = true)
public class PilotEntity extends FiscalEntity {
    @Column(nullable = false)
    private String brevet;

    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private Set<AvionTypeEntity> avionTypes =new HashSet<>();
}
