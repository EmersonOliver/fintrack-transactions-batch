package br.com.fintrack.batch.listener;

import br.com.fintrack.infra.service.FileExtractionService;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Stream;

@Component
public class FileBatchListener implements StepExecutionListener {
    private final FileExtractionService fileService;

    private Long fileControlId;
    private final List<File> files = new ArrayList<>();

    @Value("${dir.file.input}")
    private String dirInputFiles;

    public FileBatchListener(FileExtractionService fileService) {
        this.fileService = fileService;
    }

    @Override
    public void beforeStep(StepExecution stepExecution) {

        String fileName = verifyFiles();
        Long totalRows = countRows();
        String checksum = UUID.randomUUID().toString().substring(0, 5);

        stepExecution.getExecutionContext().put("fileName", fileName);
        var model = fileService.registerIncomingFile(fileName, totalRows, checksum);

        this.fileControlId = model.getFileExtractionControlId();

        fileService.markProcessing(fileControlId);
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {

        if (stepExecution.getStatus() == BatchStatus.COMPLETED) {
            fileService.markSuccess(fileControlId);
        } else {
            fileService.markFailure(fileControlId);
        }

        return ExitStatus.COMPLETED;
    }


    private String verifyFiles() {
        if (dirInputFiles != null) {
            FileSystemResource fileSystemResource = new FileSystemResource(dirInputFiles);
            var searchFiles = new File(fileSystemResource.getFile().getAbsoluteFile().getName()).listFiles();
            assert searchFiles != null;
            if (searchFiles.length > 0) {
                files.addAll(Stream.of(searchFiles).filter(f ->
                                f.getName()
                                        .endsWith(YearMonth.now() + ".csv"))
                        .toList());
                if (!files.isEmpty()) {
                    return files.get(0).getName();
                }
            }
        }
        return "";
    }

    private Long countRows() {
        File file = files.get(0);
        String line;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            AtomicLong i = new AtomicLong(0);
            while (br.readLine() != null) {
                if (i.getAndIncrement() == 0) {
                    continue;
                }
                i.incrementAndGet();
            }
            return i.get();
        } catch (Exception e) {
            return 0L;
        }
    }
}
