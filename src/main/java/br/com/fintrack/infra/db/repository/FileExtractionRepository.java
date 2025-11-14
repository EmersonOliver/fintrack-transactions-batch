package br.com.fintrack.infra.db.repository;

import br.com.fintrack.infra.db.model.FileExtractionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileExtractionRepository extends JpaRepository<FileExtractionModel, Long> {

    Optional<FileExtractionModel> findByFileName(String fileName);
}
