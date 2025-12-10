package com.universidad.biblioteca.repository;

import com.universidad.biblioteca.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Buscar usuario por email
    Optional<Usuario> findByEmail(String email);

    // Buscar usuario por cédula
    Optional<Usuario> findByCedula(String cedula);

    // Verificar si existe un email
    boolean existsByEmail(String email);

    // Verificar si existe una cédula
    boolean existsByCedula(String cedula);
}