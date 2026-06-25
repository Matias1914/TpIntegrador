package com.Programacion.TpIntegrador.Contenedor;

import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface ContenedorMapper {

    ContenedorEntity toEntity(ContenedorRequestDto contenedorRequestDto);

    ContenedorResponseDto toDto(ContenedorEntity contenedor);
}
