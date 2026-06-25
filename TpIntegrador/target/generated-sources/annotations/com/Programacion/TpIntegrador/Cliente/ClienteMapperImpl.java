package com.Programacion.TpIntegrador.Cliente;

import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-25T04:08:21-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class ClienteMapperImpl implements ClienteMapper {

    @Override
    public ClienteEntity toEntity(ClienteRequestDto clienteRequestDto) {
        if ( clienteRequestDto == null ) {
            return null;
        }

        ClienteEntity.ClienteEntityBuilder clienteEntity = ClienteEntity.builder();

        clienteEntity.razon_social( clienteRequestDto.razon_social() );
        clienteEntity.dni( clienteRequestDto.dni() );
        clienteEntity.es_vip( clienteRequestDto.es_vip() );

        return clienteEntity.build();
    }

    @Override
    public ClienteResponseDto toDto(ClienteEntity cliente) {
        if ( cliente == null ) {
            return null;
        }

        Long id = null;
        String razon_social = null;
        String dni = null;
        Boolean es_vip = null;
        Boolean activo = null;

        id = cliente.getId();
        razon_social = cliente.getRazon_social();
        dni = cliente.getDni();
        es_vip = cliente.getEs_vip();
        activo = cliente.getActivo();

        ClienteResponseDto clienteResponseDto = new ClienteResponseDto( id, razon_social, dni, es_vip, activo );

        return clienteResponseDto;
    }
}
