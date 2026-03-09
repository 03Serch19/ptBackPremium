package com.clientDT.api_envios.dto;


import lombok.Data;

@Data
public class RegisterRequest {

    private String nombre;
    private String sexo;
    private String correo;
    private String telefono;
    private String password;

}
