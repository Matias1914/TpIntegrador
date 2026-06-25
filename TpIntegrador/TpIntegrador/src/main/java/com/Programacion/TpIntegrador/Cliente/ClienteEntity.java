package com.Programacion.TpIntegrador.Cliente;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="cliente")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class ClienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="razon_social", nullable=false)
    private String razon_social;

    @Column(name="dni", nullable=false)
    private String dni;

    @Column(name="es_vip", nullable=false)
    private Boolean es_vip;

    @Column(name="activo", nullable=false)
    private Boolean activo;

}
