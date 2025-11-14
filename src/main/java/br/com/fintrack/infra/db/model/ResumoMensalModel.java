package br.com.fintrack.infra.db.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

@Data
@Entity
@Table(name = "balance_project_month", schema = "fintrack")
public class ResumoMensalModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "resumo_id")
    private UUID resumoId;

    @Column(name = "card_id")
    private UUID cardId;

    @Column(name = "owner_id")
    private UUID ownerId;

    @Column(name = "description")
    private String description;

    @Column(name = "transaction_value")
    private BigDecimal transactionValue;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "balance")
    private BigDecimal balance;

    @Column(name = "digital_account_balance")
    private BigDecimal digitalAccountBalance;

    @Column(name = "pos_balance")
    private BigDecimal posBalance;

    @Column(name = "competencia")
    private YearMonth competencia;
}
