package com.Programacion.TpIntegrador.Contenedor;

import com.Programacion.TpIntegrador.Buque.BuqueEntity;
import com.Programacion.TpIntegrador.Cliente.ClienteEntity;
import com.Programacion.TpIntegrador.Puerto.PuertoEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="contenedor")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class ContenedorEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="codigo_identificacion",nullable = false)
    private String codigo_identificacion;

    @Column(name="peso_toneladas",nullable = false)
    private Double peso_toneladas;

    @Column(name="activo",nullable = false)
    private Boolean activo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private ClienteEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "puerto_id")
    private PuertoEntity puerto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buque_id")
    private BuqueEntity buque;

}
