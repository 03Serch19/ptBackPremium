package com.clientDT.api_envios.service;


import com.clientDT.api_envios.model.ConfiguracionNegocio;
import com.clientDT.api_envios.repository.ConfiguracionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConfiguracionService {

    @Autowired
    private ConfiguracionRepository repository;

    public ConfiguracionNegocio obtener(){

        return repository.findAll().stream().findFirst().orElse(null);
    }

    public ConfiguracionNegocio actualizarCapacidad(Integer capacidad){

        ConfiguracionNegocio c = obtener();

        c.setCapacidadDiaria(capacidad);

        return repository.save(c);
    }

}