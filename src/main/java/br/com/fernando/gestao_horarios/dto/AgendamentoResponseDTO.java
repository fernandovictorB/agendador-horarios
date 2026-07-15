package br.com.fernando.gestao_horarios.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class AgendamentoResponseDTO {

    private Long id;
    private String cliente;
    private String servico;
    private String profissional;
    private String telefoneCliente;
    private LocalDateTime dataHoraAgendamento;
}
