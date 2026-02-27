package br.gov.ce.detran.vistoriacfcapi.web.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class CFCResponseDto {

    private Long id;
    private String cnpj;
    private String centroDeFormacao;
    private String fantasia;
    private String tipo;

    private List<String> telefones;

    private String email;
    private LocalDateTime data;

    private EnderecoResponseDto endereco;
    private UsuarioResponseDto usuario;
}
