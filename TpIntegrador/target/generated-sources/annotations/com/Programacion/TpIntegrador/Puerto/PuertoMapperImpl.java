package com.Programacion.TpIntegrador.Puerto;

import com.Programacion.TpIntegrador.Puerto.Dto.PuertoRequestDto;
import com.Programacion.TpIntegrador.Puerto.Dto.PuertoResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-25T04:08:21-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class PuertoMapperImpl implements PuertoMapper {

    @Override
    public PuertoEntity toEntity(PuertoRequestDto puertoRequestDto) {
        if ( puertoRequestDto == null ) {
            return null;
        }

        PuertoEntity.PuertoEntityBuilder puertoEntity = PuertoEntity.builder();

        puertoEntity.nombre( puertoRequestDto.nombre() );
        puertoEntity.pais( puertoRequestDto.pais() );

        return puertoEntity.build();
    }

    @Override
    public PuertoResponseDto toDto(PuertoEntity puerto) {
        if ( puerto == null ) {
            return null;
        }

        Long id = null;
        String nombre = null;
        String pais = null;
        Boolean activo = null;

        id = puerto.getId();
        nombre = puerto.getNombre();
        pais = puerto.getPais();
        activo = puerto.getActivo();

        PuertoResponseDto puertoResponseDto = new PuertoResponseDto( id, nombre, pais, activo );

        return puertoResponseDto;
    }
}
