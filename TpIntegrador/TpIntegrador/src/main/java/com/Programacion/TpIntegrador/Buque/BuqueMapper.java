package com.Programacion.TpIntegrador.Buque;

import com.Programacion.TpIntegrador.Buque.Dto.BuqueRequestDto;
import com.Programacion.TpIntegrador.Buque.Dto.BuqueResponseDto;
import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface BuqueMapper {

    BuqueEntity toEntity(BuqueRequestDto buqueRequestDto);

    BuqueResponseDto toDto(BuqueEntity buque);
}
