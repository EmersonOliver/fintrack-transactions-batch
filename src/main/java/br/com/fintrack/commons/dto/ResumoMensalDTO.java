package br.com.fintrack.commons.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record ResumoMensalDTO(
        String cardId,
        String description,
        String lastDigits,
        String transactionValue,
        String date) {


}
