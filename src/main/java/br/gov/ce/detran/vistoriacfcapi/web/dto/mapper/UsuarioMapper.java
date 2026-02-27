package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import java.util.List;
import java.util.stream.Collectors;

import br.gov.ce.detran.vistoriacfcapi.entity.Usuario;
import br.gov.ce.detran.vistoriacfcapi.web.dto.UsuarioCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.UsuarioResponseDto;

public class UsuarioMapper {

    public static Usuario toUsuario(UsuarioCreateDto createDto) {
        Usuario usuario = new Usuario();
        usuario.setUsername(createDto.getUsername());
        usuario.setPassword(createDto.getPassword());
        return usuario;
    }

    public static UsuarioResponseDto toDto(Usuario usuario) {
        UsuarioResponseDto dto = new UsuarioResponseDto();
        dto.setId(usuario.getId());
        dto.setUsername(usuario.getUsername());

        if (usuario.getRole() != null) {
            dto.setRole(usuario.getRole().name().replace("ROLE_", ""));
        }

        return dto;
    }

    public static List<UsuarioResponseDto> toListDto(List<Usuario> usuarios) {
        return usuarios.stream().map(UsuarioMapper::toDto).collect(Collectors.toList());
    }
}
