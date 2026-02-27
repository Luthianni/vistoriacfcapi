package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import java.util.List;
import java.util.stream.Collectors;

import br.gov.ce.detran.vistoriacfcapi.entity.Vistoria;
import br.gov.ce.detran.vistoriacfcapi.web.dto.VistoriaCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.VistoriaResponseDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class VistoriaMapper {

    public static Vistoria toVistoria(VistoriaCreateDto dto) {
        Vistoria vistoria = new Vistoria();
        vistoria.setDataAgendada(dto.getDataAgendada());
        return vistoria;
    }

    public static VistoriaResponseDto toDto(Vistoria vistoria) {
        VistoriaResponseDto dto = new VistoriaResponseDto();
        dto.setId(vistoria.getId());
        dto.setDataAgendada(vistoria.getDataAgendada());
        return dto;
    }

    public static List<VistoriaResponseDto> toListDto(List<Vistoria> vistorias) {
        return vistorias.stream().map(VistoriaMapper::toDto).collect(Collectors.toList());
    }
}
