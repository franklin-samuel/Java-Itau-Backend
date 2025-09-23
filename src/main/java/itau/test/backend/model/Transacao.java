package itau.test.backend.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public class Transacao {

    @NotNull(message = "Valor é obrigatório")
    private double valor;

    @NotNull(message = "Data é obrigatório")
    @Past
    private OffsetDateTime data;

    public Transacao() {}

    public Transacao(double valor, OffsetDateTime data) {
        this.valor = valor;
        this.data = data;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public OffsetDateTime getData() {
        return data;
    }

    public void setData(OffsetDateTime data) {
        this.data = data;
    }
}