package com.clientDT.api_envios.model;
import lombok.*;
import javax.persistence.*;

@Entity
@Table(name="configuracion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConfiguracionNegocio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int capacidadDiaria;

}
