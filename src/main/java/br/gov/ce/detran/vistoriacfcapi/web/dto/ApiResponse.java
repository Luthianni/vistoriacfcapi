package br.gov.ce.detran.vistoriacfcapi.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiResponse<T> {

    private T result;

    public static <T> ApiResponse<T> of(T data) {
        return new ApiResponse<>(data);
    }
}
