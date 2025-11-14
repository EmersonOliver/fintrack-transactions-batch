package br.com.fintrack.infra.db.repository;

import br.com.fintrack.infra.db.model.WalletModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalletRepository extends JpaRepository<WalletModel, UUID> {
    List<WalletModel> findByOwnerId(UUID ownerId);
}
