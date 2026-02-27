package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import br.gov.ce.detran.vistoriacfcapi.entity.Endereco;
import br.gov.ce.detran.vistoriacfcapi.web.dto.EnderecoCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.EnderecoResponseDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class EnderecoMapper {

    public static Endereco toEndereco(EnderecoCreateDto dto) {
        if (dto == null) {
            return null;
        }

        Endereco endereco = new Endereco();
        endereco.setEndereco(dto.getEndereco());
        endereco.setNumero(dto.getNumero());
        endereco.setBairro(dto.getBairro());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());
        endereco.setCep(dto.getCep());
        endereco.setTipoEndereco(dto.getTipoEndereco());
        endereco.setComplemento(dto.getComplemento());
        return endereco;
    }

    public static EnderecoResponseDto toDto(Endereco endereco) {
        EnderecoResponseDto dto = new EnderecoResponseDto();
        dto.setId(endereco.getId());
        dto.setCidade(endereco.getCidade());
        dto.setBairro(endereco.getBairro());
        dto.setEstado(endereco.getEstado());
        dto.setEndereco(endereco.getEndereco());
        dto.setCep(endereco.getCep());
        dto.setNumero(endereco.getNumero());
        dto.setComplemento(endereco.getComplemento());
        dto.setTipoEndereco(endereco.getTipoEndereco());
        return dto;
    }
}
