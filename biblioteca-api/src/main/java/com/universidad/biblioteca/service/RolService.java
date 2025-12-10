package com.universidad.biblioteca.service;

import com.universidad.biblioteca.entity.Rol;
import com.universidad.biblioteca.entity.RolEnum;
import com.universidad.biblioteca.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    /**
     * Obtiene un rol por su nombre
     */
    public Rol obtenerRolPorNombre(RolEnum nombre) {
        return rolRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + nombre));
    }

    /**
     * Obtiene todos los roles
     */
    public List<Rol> obtenerTodosLosRoles() {
        return rolRepository.findAll();
    }

    /**
     * Crea un nuevo rol
     */
    public Rol crearRol(RolEnum nombre, String descripcion) {
        if (rolRepository.findByNombre(nombre).isPresent()) {
            throw new RuntimeException("El rol ya existe: " + nombre);
        }

        Rol rol = new Rol(nombre, descripcion);
        return rolRepository.save(rol);
    }
}
