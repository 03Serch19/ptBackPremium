package com.clientDT.api_envios.controller;

import com.clientDT.api_envios.dto.LoginRequest;
import com.clientDT.api_envios.dto.LoginResponse;
import com.clientDT.api_envios.model.Usuario;
import com.clientDT.api_envios.service.UsuarioService;
import com.clientDT.api_envios.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UsuarioService usuarioService,
                          PasswordEncoder passwordEncoder,
                          JwtUtil jwtUtil) {

        this.usuarioService = usuarioService;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){

        Usuario usuario = usuarioService.buscarPorCorreo(request.getCorreo());

        if(!passwordEncoder.matches(request.getPassword(), usuario.getPassword())){
            throw new RuntimeException("Credenciales inválidas");
        }
         
        String token = jwtUtil.generateToken(usuario.getCorreo());

        return new LoginResponse(token);
    }

}