package com.clientDT.api_envios.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String correo;
    private String password;

}
