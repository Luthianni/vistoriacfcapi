package br.gov.ce.detran.vistoriacfcapi.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import br.gov.ce.detran.vistoriacfcapi.exception.CentroformacaoUniqueViolationException;
import br.gov.ce.detran.vistoriacfcapi.exception.CnpjUniqueViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ce.detran.vistoriacfcapi.entity.CFC;
import br.gov.ce.detran.vistoriacfcapi.entity.Endereco;
import br.gov.ce.detran.vistoriacfcapi.repository.CFCRepository;
import br.gov.ce.detran.vistoriacfcapi.repository.EnderecoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
@Service
public class CFCService {

    private static final Logger log = LoggerFactory.getLogger(CFCService.class);
    private final CFCRepository cfcRepository;
    private final EnderecoRepository enderecoRepository;

    @Transactional
    public CFC salvar(CFC cfc) {
        log.info("Salvando Centro de Formação: {}", cfc);
        // Verifica se CNPJ já existe ANTES de tentar salvar
        if (cfcRepository.existsByCnpjAndAtivoTrue(cfc.getCnpj())) {
            log.warn("Centro de Formação já existente: {}", cfc.getCnpj());
            throw new CentroformacaoUniqueViolationException(
                    "Já existe um Centro de Formação cadastrado com este CNPJ: " + cfc.getCnpj()
            );
        }
        return cfcRepository.save(cfc);
    }

    @Transactional(readOnly = true)
    public CFC buscarPorCnpj(String cnpj) {
        return cfcRepository.findByCnpj(cnpj);
    }

    @Transactional(readOnly = true)
    public CFC buscarPorId(Long id) {
        return cfcRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(String.format("CFC id=%s não encontrado no sistema", id))
        );
    }

    @Transactional(readOnly = true)
    public List<CFC> buscarTodos() {
        return cfcRepository.findAll();
    }

    @Transactional(readOnly = true)
    public boolean existsByCnpj(String cnpj) {
        return cfcRepository.existsByCnpj(cnpj);
    }
}
