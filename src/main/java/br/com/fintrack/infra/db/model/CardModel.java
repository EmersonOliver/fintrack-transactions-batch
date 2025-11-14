package br.com.fintrack.infra.db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Entity
@Table(name = "card", schema = "fintrack")
@Immutable
public class CardModel {

    @Id
    @Column(name = "card_id")
    private UUID cardId;

    @Column(name = "card_name")
    private String cardName;

    @Column(name = "owner_id")
    private UUID ownerId;

    @Column(name = "limit_available")
    private BigDecimal limitAvailable;

}
