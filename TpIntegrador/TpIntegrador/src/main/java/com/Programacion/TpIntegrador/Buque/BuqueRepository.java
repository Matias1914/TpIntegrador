package com.Programacion.TpIntegrador.Buque;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BuqueRepository extends JpaRepository<BuqueEntity,Long> {

    boolean existsByMatriculaImo(String matricula);

    Optional<BuqueEntity> findByIdAndActivoTrue(Long id);

    List<BuqueEntity> findAllByActivoTrue();
}
