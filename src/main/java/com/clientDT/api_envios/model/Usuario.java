package com.clientDT.api_envios.model;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name="usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String sexo;

    @Column(unique = true)
    private String correo;

    private String telefono;

    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol;
}
