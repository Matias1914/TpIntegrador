package com.Programacion.TpIntegrador.Buque;

import com.Programacion.TpIntegrador.Buque.Dto.BuqueRequestDto;
import com.Programacion.TpIntegrador.Buque.Dto.BuqueResponseDto;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-25T04:08:21-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class BuqueMapperImpl implements BuqueMapper {

    @Override
    public BuqueEntity toEntity(BuqueRequestDto buqueRequestDto) {
        if ( buqueRequestDto == null ) {
            return null;
        }

        BuqueEntity.BuqueEntityBuilder buqueEntity = BuqueEntity.builder();

        buqueEntity.nombre( buqueRequestDto.nombre() );
        buqueEntity.capacidad_maxima_toneladas( buqueRequestDto.capacidad_maxima_toneladas() );
        buqueEntity.estado_operativo( buqueRequestDto.estado_operativo() );

        return buqueEntity.build();
    }

    @Override
    public BuqueResponseDto toDto(BuqueEntity buque) {
        if ( buque == null ) {
            return null;
        }

        Long id = null;
        String nombre = null;
        Double capacidad_maxima_toneladas = null;
        BuqueEstado estado_operativo = null;
        List<PuertoEntity> ruta_comercial = null;

        id = buque.getId();
        nombre = buque.getNombre();
        capacidad_maxima_toneladas = buque.getCapacidad_maxima_toneladas();
        estado_operativo = buque.getEstado_operativo();
        List<PuertoEntity> list = buque.getRuta_comercial();
        if ( list != null ) {
            ruta_comercial = new ArrayList<PuertoEntity>( list );
        }

        String matricula_imo = null;

        BuqueResponseDto buqueResponseDto = new BuqueResponseDto( id, nombre, matricula_imo, capacidad_maxima_toneladas, estado_operativo, ruta_comercial );

        return buqueResponseDto;
    }
}
