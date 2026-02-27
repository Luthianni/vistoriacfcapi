package br.gov.ce.detran.vistoriacfcapi.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;

@Getter
@Schema(name = "CFCResponseWrapper")
public class CFCResponseWrapper {

    @Schema(description = "Resultado da operação")
    private CFCResponseDto result;
}
