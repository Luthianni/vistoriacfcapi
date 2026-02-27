package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import br.gov.ce.detran.vistoriacfcapi.entity.CFC;
import br.gov.ce.detran.vistoriacfcapi.entity.Endereco;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCResponseDto;

public final class CFCMapper {

    private CFCMapper() {
        // impede instanciação
    }

    /* ==========================
       DTO -> ENTITY (CREATE)
       ========================== */
    public static CFC toEntity(CFCCreateDto dto) {

        CFC cfc = new CFC();
        cfc.setCnpj(dto.getCnpj());
        cfc.setCentroDeFormacao(dto.getCentroDeFormacao());
        cfc.setFantasia(dto.getFantasia());
        cfc.setTipo(dto.getTipo());
        cfc.setTelefones(dto.getTelefones());
        cfc.setEmail(dto.getEmail());

        Endereco endereco = new Endereco();
        endereco.setCep(dto.getCep());
        endereco.setEndereco(dto.getEndereco());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setBairro(dto.getBairro());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());

        cfc.setEndereco(endereco);

        return cfc;
    }

    /* ==========================
       ENTITY -> DTO (RESPONSE)
       ========================== */
    public static CFCResponseDto toDto(CFC cfc) {

        CFCResponseDto dto = new CFCResponseDto();
        dto.setId(cfc.getId());
        dto.setCnpj(cfc.getCnpj());
        dto.setCentroDeFormacao(cfc.getCentroDeFormacao());
        dto.setFantasia(cfc.getFantasia());
        dto.setTipo(cfc.getTipo());
        dto.setTelefones(cfc.getTelefones());
        dto.setEmail(cfc.getEmail());
        dto.setData(cfc.getDataCriacao());
        dto.setEndereco(EnderecoMapper.toDto(cfc.getEndereco()));
        dto.setUsuario(UsuarioMapper.toDto(cfc.getUsuario()));

        return dto;
    }
}
