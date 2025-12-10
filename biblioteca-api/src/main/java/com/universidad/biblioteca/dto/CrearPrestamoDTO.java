package com.universidad.biblioteca.dto;

import jakarta.validation.constraints.*;

public class CrearPrestamoDTO {

    @NotNull(message = "El ID del usuario es requerido")
    @Positive(message = "El ID del usuario debe ser positivo")
    private Long usuarioId;

    @NotNull(message = "El ID del libro es requerido")
    @Positive(message = "El ID del libro debe ser positivo")
    private Long libroId;

    // Constructores
    public CrearPrestamoDTO() {}

    public CrearPrestamoDTO(Long usuarioId, Long libroId) {
        this.usuarioId = usuarioId;
        this.libroId = libroId;
    }

    // Getters y Setters
    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }
}