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
@Table(name = "wallets", schema = "fintrack")
@Immutable
public class WalletModel {

    @Id
    @Column(name = "owner_id")
    private UUID ownerId;

    @Column(name = "wallet_name")
    private String walletName;

    @Column(name = "balance")
    private BigDecimal balance;

    @Column(name = "wallet_type")
    private Integer walletType; //0 - CASH, 1 - DEBIT , 2 - DIGITAL, 3 - INVESTMENT, 4 - OTHER
}
