package com.clientDT.api_envios.repository;


import com.clientDT.api_envios.model.ConfiguracionNegocio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConfiguracionRepository
        extends JpaRepository<ConfiguracionNegocio,Long> {

}