package br.gov.ce.detran.vistoriacfcapi.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CFCCreateDto {

    @NotBlank(message = "O CNPJ é obrigatório")
    private String cnpj;

    @NotBlank(message = "O centro de formação é obrigatório")
    private String centroDeFormacao;

    @NotBlank(message = "O nome fantasia é obrigatório")
    private String fantasia;

    @NotBlank(message = "O tipo é obrigatório")
    private String tipo;

    @NotEmpty(message = "Informe ao menos um telefone")
    private List<String> telefones;

    @NotBlank
    @Email(message = "Email inválido")
    private String email;

    // Endereço
    @NotBlank private String cep;
    @NotBlank private String endereco;
    @NotBlank private String numero;
    private String complemento;
    @NotBlank private String bairro;
    @NotBlank private String cidade;
    @NotBlank private String estado;
}
