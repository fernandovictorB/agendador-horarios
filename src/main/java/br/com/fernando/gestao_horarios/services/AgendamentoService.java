package br.com.fernando.gestao_horarios.services;

import br.com.fernando.gestao_horarios.dto.AgendamentoDTO;
import br.com.fernando.gestao_horarios.dto.AgendamentoResponseDTO;
import br.com.fernando.gestao_horarios.exceptions.AgendamentoNaoEncontradoException;
import br.com.fernando.gestao_horarios.exceptions.HorarioIndisponivelException;
import br.com.fernando.gestao_horarios.infrastructure.entity.Agendamento;
import br.com.fernando.gestao_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoResponseDTO salvarAgendamento(AgendamentoDTO agendamentoDTO) {

        LocalDateTime horaAgendamento = agendamentoDTO.getDataHoraAgendamento();
        LocalDateTime horaFim = horaAgendamento.plusMinutes(1);

        Agendamento agendados = agendamentoRepository.findByServicoAndDataHoraAgendamentoBetween(agendamentoDTO.getServico(),
                horaAgendamento, horaFim);


        if (Objects.nonNull(agendados)) {
            throw new HorarioIndisponivelException("Horário já está preenchido");
        }
        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(agendamentoDTO.getCliente());
        agendamento.setServico(agendamentoDTO.getServico());
        agendamento.setTelefoneCliente(agendamentoDTO.getTelefoneCliente());
        agendamento.setDataHoraAgendamento(agendamentoDTO.getDataHoraAgendamento());
        agendamento.setProfissional("Profissional disponível");

        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);
        return converterParaResponseDTO(agendamentoSalvo);
    }

    public void deletarAgendamento(LocalDateTime dataHoraAgendamento, String cliente){
        Agendamento agendamento = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);
        if (Objects.isNull(agendamento)) {
            throw new AgendamentoNaoEncontradoException("Agendamento não encontrado");
        }
        agendamentoRepository.delete(agendamento);
    }

    public List<AgendamentoResponseDTO> buscarAgendamentosDia(LocalDate data){

        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime horaFinalDia = data.atTime(23, 59, 59);

        List<Agendamento> agendamentos = agendamentoRepository.findByDataHoraAgendamentoBetween(primeiraHoraDia, horaFinalDia);
        return agendamentos.stream().map(this::converterParaResponseDTO).toList();
    }

    public AgendamentoResponseDTO alterarAgendamento(AgendamentoDTO agendamentoDTO, String cliente, LocalDateTime dataHoraAgendamento){
        Agendamento agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);

        if(Objects.isNull(agenda)){
            throw new AgendamentoNaoEncontradoException("Horário não encontrado");
        }

        agenda.setCliente(agendamentoDTO.getCliente());
        agenda.setServico(agendamentoDTO.getServico());
        agenda.setTelefoneCliente(agendamentoDTO.getTelefoneCliente());
        agenda.setDataHoraAgendamento(agendamentoDTO.getDataHoraAgendamento());

        Agendamento atualizado = agendamentoRepository.save(agenda);
        return converterParaResponseDTO(atualizado);
    }
    private AgendamentoResponseDTO converterParaResponseDTO(Agendamento agendamento) {

        AgendamentoResponseDTO responseDTO = new AgendamentoResponseDTO();
        responseDTO.setId(agendamento.getId());
        responseDTO.setCliente(agendamento.getCliente());
        responseDTO.setServico(agendamento.getServico());
        responseDTO.setTelefoneCliente(agendamento.getTelefoneCliente());
        responseDTO.setDataHoraAgendamento(agendamento.getDataHoraAgendamento());
        responseDTO.setProfissional(agendamento.getProfissional());
        return responseDTO;
    }
}