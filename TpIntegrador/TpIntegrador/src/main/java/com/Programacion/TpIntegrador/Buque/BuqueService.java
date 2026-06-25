package com.Programacion.TpIntegrador.Buque;

import com.Programacion.TpIntegrador.Buque.Dto.BuqueRequestDto;
import com.Programacion.TpIntegrador.Buque.Dto.BuqueResponseDto;
import com.Programacion.TpIntegrador.Contenedor.ContenedorRepository;
import com.Programacion.TpIntegrador.Exceptions.EstadoInvalidoException;
import com.Programacion.TpIntegrador.Exceptions.RecursoNoEncontradoException;
import com.Programacion.TpIntegrador.Exceptions.ReglaNegocioException;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import com.Programacion.TpIntegrador.Puerto.PuertoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional

public class BuqueService {

    private final BuqueRepository buqueRepository;
    private final BuqueMapper buqueMapper;
    private final PuertoRepository puertoRepository;
    private final ContenedorRepository contenedorRepository;

    @Transactional
    public BuqueResponseDto create(BuqueRequestDto buqueRequestDto) {

        if (buqueRepository.existsByMatriculaImo(buqueRequestDto.matricula_imo()))
        {
            throw new ReglaNegocioException("Operación rechazada: El buque ya existe en el sistema con la matrícula IMO: " + buqueRequestDto.matricula_imo());
        }

        BuqueEntity buque = buqueMapper.toEntity(buqueRequestDto);
        buque.setActivo(true);

        if (buque.getEstado_operativo()==null)
        {
            buque.setEstado_operativo(BuqueEstado.EN_PUERTO);
        }

        if (!buqueRequestDto.puertosId().isEmpty())
        {
            List<PuertoEntity> puertos = buqueRequestDto.puertosId().stream()
                    .map(id -> puertoRepository.findByIdAndActivoTrue(id)
                            .orElseThrow(()-> new RecursoNoEncontradoException("Asignación de ruta fallida: El puerto con ID " + id + " no existe o está inactivo.")))
                            .toList();
            buque.setRuta_comercial(puertos);
        }
        return  buqueMapper.toDto(buqueRepository.save(buque));
    }

    @Transactional
    public List<BuqueResponseDto> listBuques()
    {
        List<BuqueEntity> buques = buqueRepository.findAllByActivoTrue();

        return buques.stream()
                .map(buqueMapper::toDto)
                .toList();
    }

    @Transactional
    public BuqueResponseDto updateBuque(Long id,BuqueRequestDto buqueRequestDto) {

        BuqueEntity buque = buqueRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Modificación fallida: El buque con ID " + id + " no existe."));

        if(!buque.getActivo()) {
            throw new EstadoInvalidoException("Operación rechazada: El buque seleccionado se encuentra inactivo en el sistema.");
        }

        if (buque.getEstado_operativo() != BuqueEstado.EN_PUERTO) {
            throw new EstadoInvalidoException("Operación rechazada: Solo se pueden modificar los datos del buque cuando su estado actual es EN_PUERTO. Estado actual: " + buque.getEstado_operativo());
        }

        buque.setNombre(buqueRequestDto.nombre());
        buque.setMatriculaImo(buqueRequestDto.matricula_imo());
        buque.setCapacidad_maxima_toneladas(buqueRequestDto.capacidad_maxima_toneladas());
        buque.setEstado_operativo(buqueRequestDto.estado_operativo());

        if (buqueRequestDto.puertosId() != null)
        {
            List<PuertoEntity> puertos = buqueRequestDto.puertosId().stream()
                    .map(puertoId -> puertoRepository.findByIdAndActivoTrue(puertoId)
                            .orElseThrow(() -> new RecursoNoEncontradoException("Actualización de ruta fallida: El puerto con ID " + puertoId + " no existe o está inactivo.")))                    .toList();
            buque.setRuta_comercial(puertos);
        }
        return buqueMapper.toDto(buqueRepository.save(buque));
    }
    @Transactional
    public void delete(Long id) {

        BuqueEntity buque = buqueRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Baja fallida: El buque con ID " + id + " no existe o ya está inactivo."));

        if (buque.getEstado_operativo() != BuqueEstado.EN_PUERTO) {
            throw new EstadoInvalidoException("Baja rechazada: No se puede dar de baja un buque cuyo estado operativo actual sea EN_RUTA.");
        }

        boolean tienenContenedores = contenedorRepository.existsByBuqueIdAndActivoTrue(id);
        if (tienenContenedores) {
            throw new ReglaNegocioException("Baja rechazada: El buque tiene contenedores cargados a bordo que se encuentran activos.");
        }

        buque.setActivo(false);
        buqueRepository.save(buque);
    }
}
