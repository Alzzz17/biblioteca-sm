package com.universidad.biblioteca.dto;

import com.universidad.biblioteca.entity.Usuario;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

public class UsuarioDTO {

    private Long id;
    private String email;
    private String nombre;
    private String cedula;
    private LocalDateTime fechaRegistro;
    private Boolean activo;
    private Set<String> roles;

    // Constructores
    public UsuarioDTO() {}

    public UsuarioDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.email = usuario.getEmail();
        this.nombre = usuario.getNombre();
        this.cedula = usuario.getCedula();
        this.fechaRegistro = usuario.getFechaRegistro();
        this.activo = usuario.getActivo();
        this.roles = usuario.getRoles().stream()
                .map(rol -> rol.getNombre().name())
                .collect(Collectors.toSet());
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public Boolean getActivo() { return activo; }
    public void setActivo(Boolean activo) { this.activo = activo; }

    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
}
