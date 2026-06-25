package com.Programacion.TpIntegrador.Buque.Dto;

import com.Programacion.TpIntegrador.Buque.BuqueEstado;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;

import java.util.List;

public record BuqueResponseDto (

       Long id,
       String nombre,
       String matricula_imo,
       Double capacidad_maxima_toneladas,
       BuqueEstado estado_operativo,
       List<PuertoEntity> ruta_comercial
){
}
