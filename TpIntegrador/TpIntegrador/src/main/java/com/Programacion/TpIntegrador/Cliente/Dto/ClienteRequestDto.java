package com.Programacion.TpIntegrador.Cliente.Dto;

public record ClienteRequestDto(
        String razon_social,
        String dni,
        Boolean es_vip
) {
}
