package com.Programacion.TpIntegrador.Puerto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="puerto")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PuertoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre", nullable=false)
    private String nombre;

    @Column(name="pais",nullable = false)
    private String pais;

    @Column(name="activo", nullable=false)
    private Boolean activo;
}
