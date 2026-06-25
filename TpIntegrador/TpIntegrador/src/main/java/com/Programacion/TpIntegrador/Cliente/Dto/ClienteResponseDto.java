package com.Programacion.TpIntegrador.Cliente.Dto;

public record ClienteResponseDto(
        Long id,
        String razon_social,
        String dni,
        Boolean es_vip,
        Boolean activo
) {
}
