package itau.test.backend.service;

import itau.test.backend.model.Transacao;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class TransacaoService {

    private ArrayList<Transacao> transacoes = new ArrayList<Transacao>();

    public void criarTransacao(double valor, OffsetDateTime data) {
        try {
            if (valor >= 0) {
                Transacao transacao = new Transacao(valor, data);
                transacoes.add(transacao);
            }
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Valor deve ser maior que zero: ", e);
        }
    }

    public ArrayList<Transacao> listarTransacoes() {
        return transacoes;
    }

    public void limpar() {
        transacoes.clear();
    }

    public ArrayList<Transacao> getTransacoes() {
        return transacoes;
    }
}
