package br.com.fintrack.batch.reader;

import br.com.fintrack.commons.dto.ResumoMensalDTO;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

@Configuration
public class FileImportsControlReaderConfig {

    @Bean
    @StepScope
    public FlatFileItemReader<ResumoMensalDTO> resumoMensalReader(
            @Value("${dir.file.input}") String inputFile,
            @Value("#{stepExecutionContext['fileName']}") String fileName
    ) {
        return new FlatFileItemReaderBuilder<ResumoMensalDTO>()
                .name("resumoMensalReader")
                .resource(new FileSystemResource(inputFile + fileName))
                .linesToSkip(1)
                .delimited()
                .delimiter(";")
                .names("cardId", "description", "lastDigits", "transactionValue", "date")
                .fieldSetMapper(fieldSet -> new ResumoMensalDTO(
                        fieldSet.readString("cardId").trim(),
                        fieldSet.readString("description").trim(),
                        fieldSet.readString("lastDigits").trim(),
                        fieldSet.readString("transactionValue").trim(),
                        fieldSet.readString("date").trim()
                ))
                .build();
    }
}
