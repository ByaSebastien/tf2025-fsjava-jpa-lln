package be.bstorm.dal.embedded;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Embeddable
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    @Column(name="address_number", nullable = false)
    private String number;
    @Column(name="address_street", nullable = false)
    private String street;
    @Column(name="address_city", nullable = false)
    private String city;
    @Column(name="address_postalCode", nullable = false)
    private String postalCode;
    @Column(name="address_country", columnDefinition = "VARCHAR(10) DEFAULT 'BE'")
    private String country;
}
