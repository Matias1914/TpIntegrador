package com.Programacion.TpIntegrador.Buque.Dto;

import com.Programacion.TpIntegrador.Buque.BuqueEstado;

import java.util.List;

public record BuqueRequestDto (
        String nombre,
        String matricula_imo,
        Double capacidad_maxima_toneladas,
        BuqueEstado estado_operativo,
        List<Long> puertosId
){
}
