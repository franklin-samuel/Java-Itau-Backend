package itau.test.backend.controller;

import itau.test.backend.model.Estatistica;
import itau.test.backend.service.EstatisticaService;
import itau.test.backend.service.TransacaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class EstatisticaController {

    private final EstatisticaService estatisticaService;

    public EstatisticaController(EstatisticaService estatisticaService) {
        this.estatisticaService = estatisticaService;
    }

    @GetMapping("/estatistica")
    public ResponseEntity<?> obterEstatisticas() {
        var stats = estatisticaService.calcularUltimasEstatisticas();
        return ResponseEntity.ok(Map.of(
                "status", 200,
                "timestamp", LocalDateTime.now(),
                "mensagem", "Estatísticas exibidas!",
                "estatisticas", stats
        ));
    }

}
