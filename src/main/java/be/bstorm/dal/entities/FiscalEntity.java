package be.bstorm.dal.entities;

import be.bstorm.dal.embedded.Address;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = true, of = {"name", "phoneNumber"})
@Entity(name = "Fiscal")
@Table
@Inheritance(strategy = InheritanceType.JOINED)
public class FiscalEntity extends BaseEntity<Long> {

    @Column(nullable = false)
    private String name;

    @Embedded
    private Address address;

    @Column(nullable = false)
    private String phoneNumber;
}
