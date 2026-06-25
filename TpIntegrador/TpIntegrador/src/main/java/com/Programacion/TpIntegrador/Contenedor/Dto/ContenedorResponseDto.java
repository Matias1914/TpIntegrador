package com.Programacion.TpIntegrador.Contenedor.Dto;

import com.Programacion.TpIntegrador.Buque.BuqueEntity;
import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;

public record ContenedorResponseDto(
        Long id,
        String codigo_identificacion,
        Double peso_toneladas,
        Boolean activo,
        ClienteEntity cliente,
        PuertoEntity puerto,
        BuqueEntity buque
) {
}
