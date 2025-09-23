package itau.test.backend.service;

import itau.test.backend.model.Estatistica;
import itau.test.backend.model.Transacao;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstatisticaService {

    private final TransacaoService transacaoService;

    public EstatisticaService(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    public Object calcularUltimasEstatisticas() {
        ArrayList<Transacao> transacoes = transacaoService.getTransacoes();

        OffsetDateTime agora = OffsetDateTime.now();
        OffsetDateTime lastMinute = agora.minusMinutes(1);

        List<Transacao> ultimasTransacoes = transacoes.stream()
                .filter(transacao -> transacao.getData().isAfter(lastMinute) && !transacao.getData().isAfter(agora))
                .toList();

        DoubleSummaryStatistics stats = ultimasTransacoes.stream()
                .mapToDouble(Transacao::getValor)
                .summaryStatistics();

        int count = ultimasTransacoes.size();
        double sum = stats.getSum();
        double avg = stats.getAverage();
        double min = stats.getMin();
        double max = stats.getMax();

        if (ultimasTransacoes.isEmpty()) {
            return new Estatistica();
        } else {
            return new Estatistica(count, sum, avg, min, max);
        }
    }
}
