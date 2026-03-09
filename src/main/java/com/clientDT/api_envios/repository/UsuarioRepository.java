package com.clientDT.api_envios.repository;
import com.clientDT.api_envios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Long>{

    Optional<Usuario> findByCorreo(String correo);

}