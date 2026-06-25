package com.Programacion.TpIntegrador.Buque;

import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name="buque")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BuqueEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="nombre",nullable = false)
    private String nombre;

    @Column(name="matricula_imo",nullable = false)
    private String matriculaImo;

    @Column(name="capacidad_maxima_toneladas",nullable = false)
    private Double capacidad_maxima_toneladas;

    @Enumerated(EnumType.STRING)
    @Column(name="estado_operativo",nullable = false)
    private BuqueEstado estado_operativo;

    @Column(name="activo",nullable = false)
    private Boolean activo;

    @ManyToMany
    @JoinTable(name="puerto_id")
    private List<PuertoEntity> ruta_comercial;
}
