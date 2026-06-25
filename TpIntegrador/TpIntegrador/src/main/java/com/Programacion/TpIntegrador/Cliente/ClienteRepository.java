package com.Programacion.TpIntegrador.Cliente;

import com.Programacion.TpIntegrador.Cliente.Dto.ClienteRequestDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Long> {

    Boolean existsByDni(String dni);

    List<ClienteEntity> findAllByActivoTrue();

    Optional<ClienteEntity> findByid(Long id);

    Optional<ClienteEntity> findByidAndActivoTrue(Long id);
}
