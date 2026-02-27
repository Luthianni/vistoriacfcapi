package br.gov.ce.detran.vistoriacfcapi.service;


import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.gov.ce.detran.vistoriacfcapi.entity.CFC;
import br.gov.ce.detran.vistoriacfcapi.exception.CnpjUniqueViolationException;
import br.gov.ce.detran.vistoriacfcapi.repository.CFCRepository;
import br.gov.ce.detran.vistoriacfcapi.web.dto.CFCCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.mapper.CFCMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CFCService {

    private final CFCRepository cfcRepository;
    private final UsuarioService usuarioService;

   @Transactional
public CFC criar(CFCCreateDto dto, Long usuarioId) {

    if (cfcRepository.existsByCnpj(dto.getCnpj())) {
        throw new CnpjUniqueViolationException("CNPJ já cadastrado");
    }

    CFC cfc = CFCMapper.toEntity(dto);
    cfc.setUsuario(usuarioService.buscarPorId(usuarioId));

    return cfcRepository.save(cfc);
}


    @Transactional(readOnly = true)
    public List<CFC> buscarTodos() {
        return cfcRepository.findAll();
    }

    @Transactional(readOnly = true)
    public CFC buscarPorId(Long id) {
        return cfcRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("CFC não encontrado"));
    }

    @Transactional(readOnly = true)
    public CFC buscarPorCnpj(String cnpj) {
        return cfcRepository.findByCnpj(cnpj);
    }
    
}

