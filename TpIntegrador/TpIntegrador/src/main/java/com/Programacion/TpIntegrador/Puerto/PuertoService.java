package com.Programacion.TpIntegrador.Puerto;

import com.Programacion.TpIntegrador.Puerto.Dto.PuertoRequestDto;
import com.Programacion.TpIntegrador.Puerto.Dto.PuertoResponseDto;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional

public class PuertoService {

    private final PuertoRepository puertoRepository;
    private final PuertoMapper puertoMapper;

    @Transactional
    public PuertoResponseDto create(PuertoRequestDto puertoRequestDto) {

        if (puertoRepository.existsByNombreAndPais(puertoRequestDto.nombre(), puertoRequestDto.pais())) {
            throw new IllegalArgumentException("El puerto ya existe en la base de datos");
        }
        PuertoEntity puerto = puertoMapper.toEntity(puertoRequestDto);
        puerto.setActivo(true);

        return puertoMapper.toDto(puertoRepository.save(puerto));
    }

    @Transactional
    public List<PuertoResponseDto> listPuertos()
    {
        List<PuertoEntity> listaPuertos = puertoRepository.findAllByActivoTrue();

        return listaPuertos.stream()
                .map(puertoMapper::toDto)
                .toList();
    }

    @Transactional
    public PuertoResponseDto updatePuerto(Long id, PuertoRequestDto puertoRequestDto) {

        PuertoEntity puerto = puertoRepository.findById(id)
                .orElseThrow(()-> new IllegalStateException("Puerto no encontrado"));

        if(!puerto.getActivo())
        {
            throw new IllegalStateException("El puerto esta inactivo");
        }

        puerto.setNombre(puertoRequestDto.nombre());
        puerto.setPais(puertoRequestDto.pais());

        PuertoEntity puertoEntity = puertoRepository.save(puerto);
        return puertoMapper.toDto(puertoEntity);
    }

    @Transactional
    public void delete(Long id)
    {
        PuertoEntity puerto = puertoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Puerto no encontrado"));

        puerto.setActivo(false);
        puertoRepository.save(puerto);
    }

}
