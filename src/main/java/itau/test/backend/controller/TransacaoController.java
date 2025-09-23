package itau.test.backend.controller;

import itau.test.backend.model.Transacao;
import itau.test.backend.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/criar")
    public ResponseEntity<?> criarTransacao(@Valid @RequestBody Transacao transacao) {
        transacaoService.criarTransacao(transacao.getValor(), transacao.getData());
        return ResponseEntity.ok(Map.of(
                "status", 200,
                "timestamp", LocalDateTime.now(),
                "mensagem", "Transação criada!",
                "transacao", transacao
        ));
    }

    @GetMapping("/listar")
    public ResponseEntity<?> listarTransacoes() {
       return ResponseEntity.ok(Map.of(
          "status", 200,
          "timestamp", LocalDateTime.now(),
          "mensagem", "Transações listadas!",
          "transacoes", transacaoService.listarTransacoes()
       ));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<?> removerTransacoes() {
        transacaoService.limpar();
        return ResponseEntity.ok(Map.of(
                "status", 200,
                "timestamp", LocalDateTime.now(),
                "mensagem", "Transações excluídas"
        ));
    }

}
