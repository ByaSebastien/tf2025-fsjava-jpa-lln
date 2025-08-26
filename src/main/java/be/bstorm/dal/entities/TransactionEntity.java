package be.bstorm.dal.entities;

import be.bstorm.dal.embedded.Address;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;

// Lombok
@Getter @Setter
@EqualsAndHashCode(of = {"id"}) @ToString(of = {"id","transactionDate"})
@NoArgsConstructor @AllArgsConstructor
// Jpa
@Entity(name = "Transaction")
@Table(name = "Transaction_")
public class TransactionEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime transactionDate;

    private long amount;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private FiscalEntity seller;

    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.MERGE})
    private FiscalEntity buyer;
}
