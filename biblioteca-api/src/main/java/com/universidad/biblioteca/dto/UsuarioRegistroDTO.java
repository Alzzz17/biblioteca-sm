package com.universidad.biblioteca.dto;

import jakarta.validation.constraints.*;

public class UsuarioRegistroDTO {

    @NotBlank(message = "El email es requerido")
    @Email(message = "El email debe ser válido")
    private String email;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String contrasena;

    @NotBlank(message = "El nombre es requerido")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "La cédula es requerida")
    @Pattern(regexp = "^[0-9]{6,20}$", message = "La cédula debe contener solo números")
    private String cedula;

    // Constructores
    public UsuarioRegistroDTO() {}

    public UsuarioRegistroDTO(String email, String contrasena, String nombre, String cedula) {
        this.email = email;
        this.contrasena = contrasena;
        this.nombre = nombre;
        this.cedula = cedula;
    }

    // Getters y Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }
}