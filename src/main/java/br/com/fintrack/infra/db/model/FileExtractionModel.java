package br.com.fintrack.infra.db.model;

import br.com.fintrack.commons.enums.FileStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "file_extraction_control", schema = "fintrack")
@SequenceGenerator(name = "sq_id_file_extract_control", sequenceName = "seq_id_file_extract_control", allocationSize = 1, schema = "fintrack")
public class FileExtractionModel {
    @Id
    @Column(name = "file_extraction_control_id")
    @GeneratedValue(generator = "sq_id_file_extract_control", strategy = GenerationType.SEQUENCE)
    private Long fileExtractionControlId;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "extract_date")
    private LocalDate extractDate;

    @Column(name = "rows_total")
    private Long rowsTotal;

    @Column(name = "rows_read")
    private Long rowsRead;

    @Column(name = "rows_inserted")
    private Long rowsInserted;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private FileStatus status;

    @Column(name = "checksum")
    private String checksum;
}
