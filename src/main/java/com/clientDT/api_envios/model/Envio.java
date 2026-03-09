package com.clientDT.api_envios.model;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="envios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String codigo;

    private LocalDate fechaEnvio;

    @Enumerated(EnumType.STRING)
    private EstadoEnvio estado;

    @ManyToOne
    @JoinColumn(name="cliente_id")
    private Usuario cliente;
}