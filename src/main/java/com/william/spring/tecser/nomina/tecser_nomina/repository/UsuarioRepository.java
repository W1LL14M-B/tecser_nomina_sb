package com.william.spring.tecser.nomina.tecser_nomina.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.william.spring.tecser.nomina.tecser_nomina.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByNombreAndCorreo(String nombre, String correo);

    boolean existsByCorreo(String correo);
}
 