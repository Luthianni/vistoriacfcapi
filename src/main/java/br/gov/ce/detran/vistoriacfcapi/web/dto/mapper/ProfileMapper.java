package br.gov.ce.detran.vistoriacfcapi.web.dto.mapper;

import java.util.List;
import java.util.stream.Collectors;

import br.gov.ce.detran.vistoriacfcapi.entity.Profile;
import br.gov.ce.detran.vistoriacfcapi.web.dto.ProfileCreateDto;
import br.gov.ce.detran.vistoriacfcapi.web.dto.ProfileResponseDto;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ProfileMapper {
    
    public static Profile toProfile(ProfileCreateDto dto) {
        Profile profile = new Profile();
        profile.setNome(dto.getNome());
        profile.setCpf(dto.getCpf());
        profile.setMatricula(dto.getMatricula());
        profile.setEmail(dto.getEmail());
        profile.setTelefone(dto.getTelefone());
        profile.setFoto(dto.getFoto());
        return profile;
    }

    public static ProfileResponseDto toDto(Profile profile) {
        ProfileResponseDto dto = new ProfileResponseDto();
        dto.setId(profile.getId());
        dto.setNome(profile.getNome());
        dto.setCpf(profile.getCpf());
        dto.setMatricula(profile.getMatricula());
        dto.setEmail(profile.getEmail());
        dto.setTelefone(profile.getTelefone());
        dto.setFoto(profile.getFoto());
        return dto;
    }

    public static List<ProfileResponseDto> toListDto(List<Profile> profiles) {
        return profiles.stream().map(profile -> toDto(profile)).collect(Collectors.toList());
    }
}
