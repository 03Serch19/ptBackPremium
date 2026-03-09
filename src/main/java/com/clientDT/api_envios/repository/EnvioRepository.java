package com.clientDT.api_envios.repository;
import com.clientDT.api_envios.model.Envio;
import com.clientDT.api_envios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EnvioRepository extends JpaRepository<Envio,Long>{

    Optional<Envio> findByCodigo(String codigo);

    List<Envio> findByFechaEnvio(LocalDate fecha);

    List<Envio> findByClienteOrderByFechaEnvioDesc(Usuario cliente);

}