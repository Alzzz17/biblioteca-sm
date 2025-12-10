package com.universidad.biblioteca.config;

import com.universidad.biblioteca.entity.Rol;
import com.universidad.biblioteca.entity.RolEnum;
import com.universidad.biblioteca.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    /**
     * Inicializa los roles por defecto en la base de datos
     */
    @Override
    public void run(String... args) throws Exception {
        // Verificar si los roles ya existen
        if (rolRepository.findByNombre(RolEnum.ADMIN).isEmpty()) {
            Rol rolAdmin = new Rol(RolEnum.ADMIN, "Administrador del sistema con permisos completos");
            rolRepository.save(rolAdmin);
            System.out.println("✓ Rol ADMIN creado exitosamente");
        }

        if (rolRepository.findByNombre(RolEnum.USUARIO).isEmpty()) {
            Rol rolUsuario = new Rol(RolEnum.USUARIO, "Usuario regular con permisos limitados");
            rolRepository.save(rolUsuario);
            System.out.println("✓ Rol USUARIO creado exitosamente");
        }
    }
}