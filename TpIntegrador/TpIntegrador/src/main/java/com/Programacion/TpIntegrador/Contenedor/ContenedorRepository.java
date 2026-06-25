package com.Programacion.TpIntegrador.Contenedor;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContenedorRepository extends JpaRepository<ContenedorEntity,Long> {

    boolean existsByClienteIdAndActivoTrue(Long clienteId);

    boolean existsByBuqueIdAndActivoTrue(Long buqueId);

    List<ContenedorEntity> findAllByActivoTrue();

    List<ContenedorEntity> findAllByBuqueIdAndActivoTrue(Long buqueId);

    Optional<ContenedorEntity> findByIdAndActivoTrue(Long id);
}
