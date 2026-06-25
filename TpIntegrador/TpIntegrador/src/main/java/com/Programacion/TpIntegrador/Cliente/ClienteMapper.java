package com.Programacion.TpIntegrador.Cliente;

import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface ClienteMapper {

    ClienteEntity toEntity(ClienteRequestDto clienteRequestDto);

    ClienteResponseDto toDto(ClienteEntity cliente);
}
