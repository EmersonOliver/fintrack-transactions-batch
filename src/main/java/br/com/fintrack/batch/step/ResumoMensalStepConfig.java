package br.com.fintrack.batch.step;

import br.com.fintrack.commons.dto.ResumoMensalDTO;
import br.com.fintrack.batch.listener.FileBatchListener;
import br.com.fintrack.infra.db.model.ResumoMensalModel;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JpaItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class ResumoMensalStepConfig {
    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    @Bean
    public Step resumoMensalStep(
            FlatFileItemReader<ResumoMensalDTO> reader,
            ItemProcessor<ResumoMensalDTO, ResumoMensalModel> resumoMensalProcessor,
            ItemWriter<ResumoMensalModel> writer,
            FileBatchListener fileListener
    ) {
        return new StepBuilder("resumoMensalStep", jobRepository)
                .<ResumoMensalDTO, ResumoMensalModel>chunk(20, transactionManager)
                .reader(reader)
                .processor(resumoMensalProcessor)
                .writer(writer)
                .listener(fileListener)
                .build();
    }

}
