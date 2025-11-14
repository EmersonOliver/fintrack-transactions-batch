package br.com.fintrack.infra.db.repository;

import br.com.fintrack.infra.db.model.CardModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CardsRepository extends JpaRepository<CardModel, UUID> {
}
