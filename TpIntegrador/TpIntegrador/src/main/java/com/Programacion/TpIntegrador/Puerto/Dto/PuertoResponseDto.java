package com.Programacion.TpIntegrador.Puerto.Dto;

public record PuertoResponseDto(
        Long id,
        String nombre,
        String pais,
        Boolean activo
) {
}
