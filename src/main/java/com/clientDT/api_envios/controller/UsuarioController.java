package com.clientDT.api_envios.controller;

import com.clientDT.api_envios.model.Usuario;
import com.clientDT.api_envios.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping("/registro")
    public Usuario registrar(@RequestBody Usuario usuario){

        return usuarioService.registrar(usuario);

    }

}
