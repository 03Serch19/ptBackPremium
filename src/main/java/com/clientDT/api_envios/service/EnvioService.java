package com.clientDT.api_envios.service;


import com.clientDT.api_envios.model.*;
import com.clientDT.api_envios.repository.ConfiguracionRepository;
import com.clientDT.api_envios.repository.EnvioRepository;
import com.clientDT.api_envios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class EnvioService {

    @Autowired
    private EnvioRepository envioRepository;

    @Autowired
    private ConfiguracionService configuracionService;

    public Envio crearEnvio(Usuario cliente){

        ConfiguracionNegocio config = configuracionService.obtener();

        LocalDate fecha = LocalDate.now();

        while(true){

            List<Envio> envios = envioRepository.findByFechaEnvio(fecha);

            if(envios.size() < config.getCapacidadDiaria()){
                break;
            }

            fecha = fecha.plusDays(1);
        }

        Envio envio = new Envio();

        envio.setCodigo(UUID.randomUUID().toString());
        envio.setFechaEnvio(fecha);
        envio.setEstado(EstadoEnvio.AGENDADO);
        envio.setCliente(cliente);

        return envioRepository.save(envio);
    }

    public Envio tracking(String codigo){

        return envioRepository
                .findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Envio no encontrado"));
    }

    public Envio cancelar(String codigo){

        Envio envio = tracking(codigo);

        if(envio.getEstado() != EstadoEnvio.AGENDADO){
            throw new RuntimeException("No se puede cancelar");
        }

        envio.setEstado(EstadoEnvio.CANCELADO);

        return envioRepository.save(envio);
    }

}