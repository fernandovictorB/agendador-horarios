package br.com.fernando.gestao_horarios.controller;

import br.com.fernando.gestao_horarios.dto.AgendamentoDTO;
import br.com.fernando.gestao_horarios.dto.AgendamentoResponseDTO;
import br.com.fernando.gestao_horarios.services.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> salvarAgendamento(@Valid @RequestBody AgendamentoDTO agendamentoDTO) {
        return ResponseEntity.status(201).body(agendamentoService.salvarAgendamento(agendamentoDTO));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarAgendamento(@RequestParam String cliente,
                                                   @RequestParam LocalDateTime dataHoraAgendamento) {

        agendamentoService.deletarAgendamento(dataHoraAgendamento, cliente);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDTO>> buscarAgendamentosDia(@RequestParam LocalDate data) {
        return ResponseEntity.ok().body(agendamentoService.buscarAgendamentosDia(data));
    }

    @PutMapping
    public ResponseEntity<AgendamentoResponseDTO> alterarAgendamentos(@Valid @RequestBody AgendamentoDTO agendamentoDTO,
                                                           @RequestParam String cliente,
                                                           @RequestParam LocalDateTime dataHoraAgendamento) {
        return ResponseEntity.ok().body(agendamentoService.alterarAgendamento(agendamentoDTO,
                cliente, dataHoraAgendamento));
    }
}