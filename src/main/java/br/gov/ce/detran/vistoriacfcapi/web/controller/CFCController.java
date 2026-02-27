package br.gov.ce.detran.vistoriacfcapi.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.ce.detran.vistoriacfcapi.entity.CFC;
import br.gov.ce.detran.vistoriacfcapi.jwt.JwtUserDetails;
import br.gov.ce.detran.vistoriacfcapi.service.CFCService;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCResponseDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCResponseWrapper;
import br.gov.ce.detran.vistoriacfcapi.web.dto.mapper.CFCMapper;
import br.gov.ce.detran.vistoriacfcapi.web.exception.ErrorMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "CFC", description = "Contém todas as operações relativas ao recurso de um Centro de Formacao de Condutores")
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/centroFormacaoCondutores")
public class CFCController {

        private final CFCService cfcService;

        @Operation(summary = "Criar um novo Centro de Formação de Condutores", description = "Recurso para criar um novo cfc vinculado a um usuário cadastrado. "
                        +
                        "Requisição exige uso de um bearer token.'", responses = {
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Recurso criado com sucesso", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = CFCResponseWrapper.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "CNPJ já possui cadastrado no sistema", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "422", description = "Recurso não processados por falta de dados ou dados invalidos", content = @Content(mediaType = "Application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Recurso não permiti ao perfil SERVIDOR", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class)))
                        })

        @PostMapping
        public ResponseEntity<br.gov.ce.detran.vistoriacfcapi.web.dto.ApiResponse<CFCResponseDto>> create(
                        @RequestBody @Valid CFCCreateDto dto,
                        @AuthenticationPrincipal JwtUserDetails user) {

                CFC cfc = cfcService.criar(dto, user.getId());
                System.out.println(dto.getTelefones());               
                return ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(br.gov.ce.detran.vistoriacfcapi.web.dto.ApiResponse.of(
                                                CFCMapper.toDto(cfc)));
        }

        @Operation(summary = "Buscar um Centro de Formação de Condutores por ID", description = "Recurso para buscar um CFC com base no ID. "
                        +
                        "Requisição exige uso de um bearer token e role ADMIN.", responses = {
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Recurso encontrado com sucesso", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = CFCResponseWrapper.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Centro de Formação não encontrado", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Recurso não permitido ao perfil", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class)))
                        })
        @GetMapping("/{id}")
        @PreAuthorize("hasRole('ADMIN')")
        public ResponseEntity<CFCResponseDto> getById(@PathVariable Long id) {
                CFC cfc = cfcService.buscarPorId(id);
                if (cfc == null) {
                        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
                return ResponseEntity.ok(CFCMapper.toDto(cfc));
        }

        @Operation(summary = "Buscar um Centro de Formação de Condutores por CNPJ", description = "Recurso para buscar um CFC com base no CNPJ. "
                        +
                        "Requisição exige uso de um bearer token, se necessário.", responses = {
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Recurso encontrado com sucesso", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = CFCResponseWrapper.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Centro de Formação não encontrado", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class))),
                                        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "403", description = "Recurso não permitido ao perfil", content = @Content(mediaType = "application/json;charset=UTF-8", schema = @Schema(implementation = ErrorMessage.class)))
                        })
        @GetMapping("/cnpj/{cnpj}")
        @PreAuthorize("hasAnyRole('USER', 'ADMIN')") // Alterado para aceitar ambas as roles
        public ResponseEntity<CFCResponseDto> getByCnpj(@PathVariable String cnpj) {
                CFC cfc = cfcService.buscarPorCnpj(cnpj);
                if (cfc == null) {
                        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
                }
                return ResponseEntity.ok(CFCMapper.toDto(cfc));
        }

}