package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import br.gov.ce.detran.vistoriacfcapi.entity.Agendamento;
import br.gov.ce.detran.vistoriacfcapi.web.dto.AgendamentoResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AgendamentoMapper {

    public static AgendamentoResponseDto toDto(Agendamento agendamento) {
        return new AgendamentoResponseDto(agendamento);
    }

    public static List<AgendamentoResponseDto> toListDto(List<Agendamento> agendamentos) {
        return agendamentos.stream()
                .map(AgendamentoMapper::toDto)
                .collect(Collectors.toList());
    }
}
