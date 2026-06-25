package com.Programacion.TpIntegrador.Cliente;

import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import com.Programacion.TpIntegrador.Cliente.Dto.ClienteResponseDto;
import com.Programacion.TpIntegrador.Contenedor.ContenedorRepository;
import com.Programacion.TpIntegrador.Exceptions.EstadoInvalidoException;
import com.Programacion.TpIntegrador.Exceptions.RecursoNoEncontradoException;
import com.Programacion.TpIntegrador.Exceptions.ReglaNegocioException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional

public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final ContenedorRepository contenedorRepository;

    @Transactional
    public ClienteResponseDto create(ClienteRequestDto clienteRequestDto) {

        if(clienteRepository.existsByDni(clienteRequestDto.dni()))
        {
            throw new ReglaNegocioException("Operación rechazada: Ya existe un cliente registrado en el sistema con el DNI/CUIT: " + clienteRequestDto.dni());
        }
        ClienteEntity cliente = clienteMapper.toEntity(clienteRequestDto);
        cliente.setEs_vip(false);
        cliente.setActivo(true);

        return clienteMapper.toDto(clienteRepository.save(cliente));
    }

    public List<ClienteResponseDto> listClientes()
    {
        List<ClienteEntity> listaClientes = clienteRepository.findAllByActivoTrue();
        return listaClientes.stream()
                .map(clienteMapper::toDto)
                .toList();
    }

    public ClienteResponseDto updateCliente(Long id,ClienteRequestDto clienteRequestDto) {

        ClienteEntity cliente = clienteRepository.findByid(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Modificación fallida: El cliente con ID " + id + " no existe en el sistema."));

        if (!cliente.getActivo())
        {
            throw new EstadoInvalidoException("Operación rechazada: No se pueden modificar los datos de un cliente que se encuentra inactivo.");
        }

        cliente.setRazon_social(clienteRequestDto.razon_social());
        cliente.setDni(clienteRequestDto.dni());
        cliente.setEs_vip(clienteRequestDto.es_vip());

        ClienteEntity updatedCliente = clienteRepository.save(cliente);
        return clienteMapper.toDto(updatedCliente);
    }

    @Transactional
    public void delete(Long id) {

        ClienteEntity cliente = clienteRepository.findByidAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Baja fallida: El cliente con ID " + id + " no existe o ya fue dado de baja."));

        boolean contenedorActivo = contenedorRepository.existsByClienteIdAndActivoTrue(id);

        if (contenedorActivo)
            {
                throw new ReglaNegocioException("Baja rechazada: El cliente con ID " + id + " no puede ser eliminado porque tiene contenedores asociados que están activos.");
            }

        cliente.setActivo(false);
        clienteRepository.save(cliente);
    }
}
