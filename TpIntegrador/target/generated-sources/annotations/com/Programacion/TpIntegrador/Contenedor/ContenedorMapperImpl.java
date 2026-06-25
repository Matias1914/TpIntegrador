package com.Programacion.TpIntegrador.Contenedor;

import com.Programacion.TpIntegrador.Buque.BuqueEntity;
import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorResponseDto;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-25T05:58:51-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class ContenedorMapperImpl implements ContenedorMapper {

    @Override
    public ContenedorEntity toEntity(ContenedorRequestDto contenedorRequestDto) {
        if ( contenedorRequestDto == null ) {
            return null;
        }

        ContenedorEntity.ContenedorEntityBuilder contenedorEntity = ContenedorEntity.builder();

        contenedorEntity.codigo_identificacion( contenedorRequestDto.codigo_identificacion() );
        contenedorEntity.peso_toneladas( contenedorRequestDto.peso_toneladas() );

        return contenedorEntity.build();
    }

    @Override
    public ContenedorResponseDto toDto(ContenedorEntity contenedor) {
        if ( contenedor == null ) {
            return null;
        }

        Long id = null;
        String codigo_identificacion = null;
        Double peso_toneladas = null;
        Boolean activo = null;
        ClienteEntity cliente = null;
        PuertoEntity puerto = null;
        BuqueEntity buque = null;

        id = contenedor.getId();
        codigo_identificacion = contenedor.getCodigo_identificacion();
        peso_toneladas = contenedor.getPeso_toneladas();
        activo = contenedor.getActivo();
        cliente = contenedor.getCliente();
        puerto = contenedor.getPuerto();
        buque = contenedor.getBuque();

        ContenedorResponseDto contenedorResponseDto = new ContenedorResponseDto( id, codigo_identificacion, peso_toneladas, activo, cliente, puerto, buque );

        return contenedorResponseDto;
    }
}
