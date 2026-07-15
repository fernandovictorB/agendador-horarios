package br.com.fernando.gestao_horarios.dto;

import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

@Getter
@Setter
public class AgendamentoDTO {

    @NotBlank
    private String cliente;

    @NotNull
    private LocalDateTime dataHoraAgendamento;

    @NotBlank
    private String servico;

    @NotBlank
    private String telefoneCliente;
}
