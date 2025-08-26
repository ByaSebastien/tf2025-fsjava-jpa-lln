package be.bstorm.dal.entities.fiscal;

import be.bstorm.dal.entities.FiscalEntity;
import jakarta.persistence.Entity;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity(name = "Mecanicien")
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class MecanicienEntity extends FiscalEntity {

}
