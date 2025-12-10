package com.universidad.biblioteca.dto;

import jakarta.validation.constraints.*;

public class CrearLibroDTO {

    @NotBlank(message = "El ISBN es requerido")
    @Pattern(regexp = "^[0-9-]{10,17}$", message = "El ISBN debe ser válido")
    private String isbn;

    @NotBlank(message = "El título es requerido")
    @Size(min = 3, max = 200, message = "El título debe tener entre 3 y 200 caracteres")
    private String titulo;

    @NotBlank(message = "El autor es requerido")
    @Size(min = 3, max = 100, message = "El autor debe tener entre 3 y 100 caracteres")
    private String autor;

    @Size(max = 1000, message = "La descripción no debe exceder 1000 caracteres")
    private String descripcion;

    @NotNull(message = "La cantidad es requerida")
    @Positive(message = "La cantidad debe ser mayor a 0")
    private Integer cantidadTotal;

    // Constructores
    public CrearLibroDTO() {}

    public CrearLibroDTO(String isbn, String titulo, String autor, String descripcion, Integer cantidadTotal) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.descripcion = descripcion;
        this.cantidadTotal = cantidadTotal;
    }

    // Getters y Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getCantidadTotal() { return cantidadTotal; }
    public void setCantidadTotal(Integer cantidadTotal) { this.cantidadTotal = cantidadTotal; }
}
