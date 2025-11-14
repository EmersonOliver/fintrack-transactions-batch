package br.com.fintrack.batch.writer;

import br.com.fintrack.batch.processor.ResumoMensalProcessor;
import br.com.fintrack.infra.db.model.ResumoMensalModel;
import br.com.fintrack.infra.db.repository.ResumoMensalRepository;
import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collection;

@Configuration
@RequiredArgsConstructor
public class ResumoMensagelWriterConfig {

    private final ResumoMensalRepository repository;

    @Bean
    public ItemWriter<ResumoMensalModel> resumoWriter(ResumoMensalProcessor resumoMensalProcessor) {
       return items-> {
           Collection<ResumoMensalModel> consolidados = resumoMensalProcessor.flush();
           repository.saveAll(consolidados);
       };
    }
}
