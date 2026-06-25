package com.Programacion.TpIntegrador.Contenedor.Dto;

public record ContenedorRequestDto(
        String codigo_identificacion,
        Double peso_toneladas,
        Long id_cliente,
        Long id_puerto
) {
}
