package com.Programacion.TpIntegrador.Puerto;

import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import com.Programacion.TpIntegrador.Puerto.Dto.PuertoRequestDto;
import com.Programacion.TpIntegrador.Puerto.Dto.PuertoResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface PuertoMapper {

    PuertoEntity toEntity(PuertoRequestDto puertoRequestDto);

    PuertoResponseDto toDto(PuertoEntity puerto);
}
