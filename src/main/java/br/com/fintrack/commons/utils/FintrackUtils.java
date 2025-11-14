package br.com.fintrack.commons.utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class FintrackUtils {
    public static BigDecimal normalize(String raw) {
        if (raw == null || raw.equals("-") || raw.isBlank()) return BigDecimal.ZERO;

        return new BigDecimal(
                raw.replace("R$", "")
                        .replace(".", "")
                        .replace(",", ".")
                        .trim()
        );
    }

    public static YearMonth normalizeYearMonth(String raw) {

        if (raw == null || raw.isBlank()) {
            return YearMonth.now();
        }

        raw = raw.trim();

        // yyyy-MM-dd → yyyy-MM
        if (raw.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return YearMonth.parse(raw.substring(0, 7));
        }

        // dd/MM/yyyy → yyyy-MM
        if (raw.matches("\\d{2}/\\d{2}/\\d{4}")) {
            var parts = raw.split("/");
            return YearMonth.of(Integer.parseInt(parts[2]), Integer.parseInt(parts[1]));
        }

        // yyyy-MM
        if (raw.matches("\\d{4}-\\d{2}")) {
            return YearMonth.parse(raw);
        }

        // yyyy/MM
        if (raw.matches("\\d{4}/\\d{2}")) {
            return YearMonth.parse(raw.replace("/", "-"));
        }

        // "Novembro/2025"
        try {
            var formatter = DateTimeFormatter.ofPattern("MMMM/yyyy", new Locale("pt", "BR"));
            var ld = LocalDate.parse("01/" + raw, DateTimeFormatter.ofPattern("dd/MMMMM/yyyy", new Locale("pt", "BR")));
            return YearMonth.from(ld);
        } catch (Exception ignored) {
        }

        // fallback seguro
        return YearMonth.now();
    }

}
