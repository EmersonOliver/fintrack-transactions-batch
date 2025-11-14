package br.com.fintrack.infra.db.repository;

import br.com.fintrack.infra.db.model.ResumoMensalModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ResumoMensalRepository extends JpaRepository<ResumoMensalModel, UUID> {


}
