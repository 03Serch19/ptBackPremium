package com.clientDT.api_envios.controller;


import com.clientDT.api_envios.model.ConfiguracionNegocio;
import com.clientDT.api_envios.service.ConfiguracionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ConfiguracionService configuracionService;

    @PutMapping("/capacidad/{capacidad}")
    public ConfiguracionNegocio cambiarCapacidad(@PathVariable Integer capacidad){

        return configuracionService.actualizarCapacidad(capacidad);
    }

}