package com.Programacion.TpIntegrador.Contenedor;

import com.Programacion.TpIntegrador.Buque.BuqueEntity;
import com.Programacion.TpIntegrador.Buque.BuqueEstado;
import com.Programacion.TpIntegrador.Buque.BuqueRepository;
import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Cliente.ClienteRepository;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorEmbaqueRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorRequestDto;
import com.Programacion.TpIntegrador.Contenedor.Dto.ContenedorResponseDto;
import com.Programacion.TpIntegrador.Exceptions.EstadoInvalidoException;
import com.Programacion.TpIntegrador.Exceptions.RecursoNoEncontradoException;
import com.Programacion.TpIntegrador.Exceptions.ReglaNegocioException;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import com.Programacion.TpIntegrador.Puerto.PuertoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional

public class ContenedorService {

    private final ContenedorRepository contenedorRepository;
    private final ContenedorMapper contenedorMapper;
    private final ClienteRepository clienteRepository;

    private final PuertoRepository puertoRepository;

    private final BuqueRepository buqueRepository;

    @Transactional
    public ContenedorResponseDto create(ContenedorRequestDto contenedorRequestDto) {

        ClienteEntity cliente = clienteRepository.findByidAndActivoTrue(contenedorRequestDto.id_cliente())
                .orElseThrow(() -> new RecursoNoEncontradoException("Alta fallida: El cliente con ID " + contenedorRequestDto.id_cliente() + " no existe o está inactivo."));

        PuertoEntity puerto = puertoRepository.findByIdAndActivoTrue(contenedorRequestDto.id_puerto())
                .orElseThrow(() -> new RecursoNoEncontradoException("Alta fallida: El puerto de destino con ID " + contenedorRequestDto.id_puerto() + " no existe o está inactivo."));

        ContenedorEntity contenedor = contenedorMapper.toEntity(contenedorRequestDto);
        contenedor.setCliente(cliente);
        contenedor.setPuerto(puerto);
        contenedor.setActivo(true);
        contenedor.setBuque(null);

        return contenedorMapper.toDto(contenedorRepository.save(contenedor));
    }

    @Transactional
    public List<ContenedorResponseDto> listContenedores(){

        return contenedorRepository.findAllByActivoTrue().stream()
                .map(contenedorMapper::toDto)
                .toList();
    }

    @Transactional
    public ContenedorResponseDto updateContenedor(Long id, ContenedorRequestDto contenedorRequestDto) {

        ContenedorEntity contenedor = contenedorRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Modificación fallida: El contenedor con ID " + id + " no existe o está inactivo."));

        ClienteEntity cliente = clienteRepository.findByidAndActivoTrue(contenedorRequestDto.id_cliente())
                .orElseThrow(() -> new RecursoNoEncontradoException("Modificación fallida: El cliente asignado con ID " + contenedorRequestDto.id_cliente() + " no existe o está inactivo."));

        PuertoEntity puerto = puertoRepository.findByIdAndActivoTrue(contenedorRequestDto.id_puerto())
                .orElseThrow(() -> new RecursoNoEncontradoException("Modificación fallida: El puerto de destino asignado con ID " + contenedorRequestDto.id_puerto() + " no existe o está inactivo."));

        if (contenedor.getBuque() != null){
            throw new EstadoInvalidoException("Operación rechazada: No se pueden modificar los datos de un contenedor que ya se encuentra a bordo de un buque.");
        }

        contenedor.setCodigo_identificacion(contenedorRequestDto.codigo_identificacion());
        contenedor.setPeso_toneladas(contenedorRequestDto.peso_toneladas());
        contenedor.setCliente(cliente);
        contenedor.setPuerto(puerto);

        return contenedorMapper.toDto(contenedorRepository.save(contenedor));
    }

    @Transactional
    public ContenedorResponseDto embarcar(Long id, ContenedorEmbaqueRequestDto  contenedorEmbaqueRequestDto) {

        ContenedorEntity contenedor = contenedorRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Embarque fallido: El contenedor con ID " + id + " no existe o está inactivo."));

        BuqueEntity buque = buqueRepository.findByIdAndActivoTrue(contenedorEmbaqueRequestDto.id_buque())
                .orElseThrow(() -> new RecursoNoEncontradoException("Embarque fallido: El buque de destino con ID " + contenedorEmbaqueRequestDto.id_buque() + " no existe o está inactivo."));

        if (buque.getEstado_operativo() != BuqueEstado.EN_PUERTO) {
            throw new EstadoInvalidoException("Operación rechazada: El buque seleccionado no está disponible para embarques. Su estado actual es: " + buque.getEstado_operativo());
        }

        // Se verifica que el puerto de destino del contenedor pertenezca a la lista de puertos que recorre el buque.
        boolean puertoRuta = buque.getRuta_comercial().contains(contenedor.getPuerto());
        if (!puertoRuta) {
            throw new ReglaNegocioException("Operación rechazada: El puerto de destino del contenedor (" + contenedor.getPuerto().getNombre() + ") no forma parte de la ruta comercial asignada al buque.");
        }

        // Recupera todos los contenedores activos que ya están asignados a este buque en la base de datos.
        List<ContenedorEntity> contenedoresABordo = contenedorRepository.findAllByBuqueIdAndActivoTrue(buque.getId());

        // Suma el tonelaje de cada contenedor a bordo para obtener el peso total actual.
        double pesoActualBuque = 0.0;
        for (ContenedorEntity c : contenedoresABordo)
        {
            pesoActualBuque += c.getPeso_toneladas();
        }

        // Evalúa si el peso del nuevo contenedor supera la capacidad máxima permitida por el buque.
        if (pesoActualBuque + contenedor.getPeso_toneladas() > buque.getCapacidad_maxima_toneladas())
        {
            if (!contenedor.getCliente().getEs_vip()) {
                throw new ReglaNegocioException("Capacidad excedida: El buque no dispone de espacio suficiente en toneladas para albergar esta carga de categoría Regular.");
            }

            double pesoMinimo = (pesoActualBuque + contenedor.getPeso_toneladas()) - buque.getCapacidad_maxima_toneladas();
            //Busca un candidato que sea compatible paraluego desalojarlo
            ContenedorEntity candidatoDesembarcar = null;
            for (ContenedorEntity c : contenedoresABordo) {

                boolean noEsVip = !c.getCliente().getEs_vip();
                boolean tienePesoSuficiente = c.getPeso_toneladas() >= pesoMinimo;

                if (noEsVip && tienePesoSuficiente) {
                    candidatoDesembarcar = c;
                    break;
                }
            }
            if (candidatoDesembarcar == null) {
                throw new ReglaNegocioException("Overbooking fallido: No existen contenedores de clientes regulares a bordo que liberen las " + pesoMinimo + " toneladas mínimas requeridas por el cliente VIP.");
            }
            candidatoDesembarcar.setBuque(null);
            contenedorRepository.save(candidatoDesembarcar);
        }
        contenedor.setBuque(buque);
        return contenedorMapper.toDto(contenedorRepository.save(contenedor));
    }

    @Transactional
    public void delete(Long id){
        ContenedorEntity contenedor = contenedorRepository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Baja fallida: El contenedor con ID " + id + " no existe o ya está inactivo."));

        if (contenedor.getBuque() != null && contenedor.getBuque().getEstado_operativo() == BuqueEstado.EN_RUTA) {
            throw new EstadoInvalidoException("Baja rechazada: No se puede eliminar un contenedor cuyo buque asignado se encuentra actualmente EN_RUTA navegando en alta mar.");
        }
        contenedor.setActivo(false);
        contenedorRepository.save(contenedor);
    }

}
