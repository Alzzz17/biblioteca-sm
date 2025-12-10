package com.universidad.biblioteca.dto;

import com.universidad.biblioteca.entity.Libro;
import java.time.LocalDateTime;

public class LibroDTO {

    private Long id;
    private String isbn;
    private String titulo;
    private String autor;
    private String descripcion;
    private Integer cantidadDisponible;
    private Integer cantidadTotal;
    private Boolean disponible;
    private LocalDateTime fechaRegistro;

    // Constructores
    public LibroDTO() {}

    public LibroDTO(Libro libro) {
        this.id = libro.getId();
        this.isbn = libro.getIsbn();
        this.titulo = libro.getTitulo();
        this.autor = libro.getAutor();
        this.descripcion = libro.getDescripcion();
        this.cantidadDisponible = libro.getCantidadDisponible();
        this.cantidadTotal = libro.getCantidadTotal();
        this.disponible = libro.getDisponible();
        this.fechaRegistro = libro.getFechaRegistro();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getCantidadDisponible() { return cantidadDisponible; }
    public void setCantidadDisponible(Integer cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    public Integer getCantidadTotal() { return cantidadTotal; }
    public void setCantidadTotal(Integer cantidadTotal) { this.cantidadTotal = cantidadTotal; }

    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}