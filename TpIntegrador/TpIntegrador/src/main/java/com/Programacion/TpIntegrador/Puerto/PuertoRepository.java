package com.Programacion.TpIntegrador.Puerto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PuertoRepository extends JpaRepository<PuertoEntity, Long> {

    boolean existsByNombreAndPais(String nombre, String pais);

    List<PuertoEntity> findAllByActivoTrue();

    Optional<PuertoEntity> findByIdAndActivoTrue(Long id);

    Optional<PuertoEntity> findById(Long id);

}
