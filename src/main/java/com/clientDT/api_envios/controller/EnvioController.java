package com.clientDT.api_envios.controller;


import com.clientDT.api_envios.model.*;
import com.clientDT.api_envios.service.EnvioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/envios")
public class EnvioController {

    @Autowired
    private EnvioService envioService;

    @PostMapping("/solicitar")
    public Envio solicitar(@RequestBody Usuario cliente){

        return envioService.crearEnvio(cliente);
    }

    @GetMapping("/tracking/{codigo}")
    public Envio tracking(@PathVariable String codigo){

        return envioService.tracking(codigo);
    }

    @PutMapping("/cancelar/{codigo}")
    public Envio cancelar(@PathVariable String codigo){

        return envioService.cancelar(codigo);
    }

}
