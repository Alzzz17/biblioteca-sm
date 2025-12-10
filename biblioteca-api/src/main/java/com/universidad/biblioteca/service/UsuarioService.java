package com.universidad.biblioteca.service;

import com.universidad.biblioteca.entity.Usuario;
import com.universidad.biblioteca.entity.Rol;
import com.universidad.biblioteca.entity.RolEnum;
import com.universidad.biblioteca.repository.UsuarioRepository;
import com.universidad.biblioteca.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Registra un nuevo usuario con rol USUARIO
     */
    public Usuario registrarUsuario(String email, String contrasena, String nombre, String cedula) {
        // Validar si el email ya existe
        if (usuarioRepository.existsByEmail(email)) {
            throw new RuntimeException("El email ya está registrado");
        }

        // Validar si la cédula ya existe
        if (usuarioRepository.existsByCedula(cedula)) {
            throw new RuntimeException("La cédula ya está registrada");
        }

        Usuario usuario = new Usuario(email, passwordEncoder.encode(contrasena), nombre, cedula);

        // Asignar rol USUARIO por defecto
        Rol rolUsuario = rolRepository.findByNombre(RolEnum.USUARIO)
                .orElseThrow(() -> new RuntimeException("Rol USUARIO no encontrado"));

        usuario.getRoles().add(rolUsuario);

        return usuarioRepository.save(usuario);
    }

    /**
     * Obtiene un usuario por ID
     */
    public Usuario obtenerUsuarioPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));
    }

    /**
     * Obtiene un usuario por email
     */
    public Usuario obtenerUsuarioPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + email));
    }

    /**
     * Obtiene un usuario por cédula
     */
    public Usuario obtenerUsuarioPorCedula(String cedula) {
        return usuarioRepository.findByCedula(cedula)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con cédula: " + cedula));
    }

    /**
     * Actualiza datos del usuario
     */
    public Usuario actualizarUsuario(Long id, String nombre, String cedula) {
        Usuario usuario = obtenerUsuarioPorId(id);

        // Validar que la nueva cédula no esté registrada en otro usuario
        if (!usuario.getCedula().equals(cedula) && usuarioRepository.existsByCedula(cedula)) {
            throw new RuntimeException("La cédula ya está registrada en otro usuario");
        }

        usuario.setNombre(nombre);
        usuario.setCedula(cedula);

        return usuarioRepository.save(usuario);
    }

    /**
     * Desactiva un usuario
     */
    public Usuario desactivarUsuario(Long id) {
        Usuario usuario = obtenerUsuarioPorId(id);
        usuario.setActivo(false);
        return usuarioRepository.save(usuario);
    }

    /**
     * Activa un usuario
     */
    public Usuario activarUsuario(Long id) {
        Usuario usuario = obtenerUsuarioPorId(id);
        usuario.setActivo(true);
        return usuarioRepository.save(usuario);
    }
}
