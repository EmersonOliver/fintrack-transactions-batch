package br.com.fintrack.batch.processor;

import br.com.fintrack.commons.dto.ResumoMensalDTO;
import br.com.fintrack.infra.db.model.ResumoMensalModel;
import br.com.fintrack.infra.db.model.WalletModel;
import br.com.fintrack.infra.db.repository.CardsRepository;
import br.com.fintrack.infra.db.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static br.com.fintrack.commons.utils.FintrackUtils.normalize;
import static br.com.fintrack.commons.utils.FintrackUtils.normalizeYearMonth;

@Component
@RequiredArgsConstructor
@StepScope
public class ResumoMensalProcessor implements ItemProcessor<ResumoMensalDTO, ResumoMensalModel> {

    private final CardsRepository cardsRepository;
    private final WalletRepository walletRepository;

    private final Map<UUID, ResumoMensalModel> acumulado = new HashMap<>();
    private BigDecimal saldo = BigDecimal.ZERO;

    @Override
    public ResumoMensalModel process(ResumoMensalDTO item) throws Exception {
        UUID cardId = UUID.fromString(item.cardId());
        var card = cardsRepository.findById(cardId).orElse(null);

        if (card == null) return null;

        BigDecimal valor = normalize(item.transactionValue());
        YearMonth competencia = normalizeYearMonth(item.date());

        var wallet = walletRepository.findByOwnerId(card.getOwnerId());

         saldo = wallet.stream()
                .filter(w -> w.getWalletType().equals(1))
                .map(WalletModel::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal digitalSaldo = wallet.stream()
                .filter(w -> w.getWalletType().equals(2))
                .map(WalletModel::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        ResumoMensalModel resumo = acumulado.getOrDefault(cardId, new ResumoMensalModel());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        resumo.setCardId(cardId);
        resumo.setTransactionDate(LocalDate.parse(item.date(), formatter));
        resumo.setCompetencia(competencia);
        resumo.setDescription(card.getCardName());
        resumo.setBalance(saldo);
        resumo.setCardId(cardId);
        resumo.setOwnerId(card.getOwnerId());
        resumo.setDigitalAccountBalance(digitalSaldo);

        BigDecimal atual = resumo.getTransactionValue() == null ? BigDecimal.ZERO : resumo.getTransactionValue();
        resumo.setTransactionValue(atual.add(valor));

        resumo.setPosBalance(saldo.subtract(resumo.getTransactionValue()));

        acumulado.put(cardId, resumo);

        return null;
    }

    public Collection<ResumoMensalModel> flush() {
        return acumulado.values();
    }

}
