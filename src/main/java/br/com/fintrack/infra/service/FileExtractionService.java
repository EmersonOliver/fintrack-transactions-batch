package br.com.fintrack.infra.service;

import br.com.fintrack.commons.enums.FileStatus;
import br.com.fintrack.infra.db.model.FileExtractionModel;
import br.com.fintrack.infra.db.repository.FileExtractionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@Transactional
@RequiredArgsConstructor
public class FileExtractionService {

    private final FileExtractionRepository repository;

    public FileExtractionModel registerIncomingFile(String fileName, Long totalRows, String checksum) {

        var existing = repository.findByFileName(fileName);
        if (existing.isPresent()) {
            var file = existing.get();
            if (file.getStatus() == FileStatus.PROCESSED) {
                throw new IllegalStateException("Arquivo já processado: " + fileName);
            }
            if (checksum.equals(file.getChecksum())) {
                throw new IllegalStateException("Arquivo já registrado e aguardando processamento: " + fileName);
            }
        }

        FileExtractionModel model = new FileExtractionModel();
        model.setFileName(fileName);
        model.setExtractDate(LocalDate.now());
        model.setRowsTotal(totalRows);
        model.setRowsRead(0L);
        model.setRowsInserted(0L);
        model.setChecksum(checksum);
        model.setStatus(FileStatus.RECEIVED);

        return repository.save(model);
    }

    public void markProcessing(Long id) {
        FileExtractionModel model = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Arquivo não encontrado"));

        model.setStatus(FileStatus.PROCESSING);
    }

    public void updateProgress(Long id, long rowsRead, long rowsInserted) {
        FileExtractionModel model = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Arquivo não encontrado"));

        model.setRowsRead(rowsRead);
        model.setRowsInserted(rowsInserted);
    }

    public void markSuccess(Long id) {
        FileExtractionModel model = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Arquivo não encontrado"));

        model.setStatus(FileStatus.PROCESSED);
    }

    public void markFailure(Long id) {
        FileExtractionModel model = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Arquivo não encontrado"));

        model.setStatus(FileStatus.FAILED);
    }
}
