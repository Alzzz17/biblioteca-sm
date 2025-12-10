package com.universidad.biblioteca.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.universidad.biblioteca.entity.Prestamo;
import java.time.LocalDateTime;

public class PrestamoDTO {

    private Long id;
    private Long usuarioId;
    private String usuarioNombre;
    private Long libroId;
    private String libroTitulo;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaPrestamo;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaDevolucionEsperada;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fechaDevolucionReal;

    private String estado;
    private Boolean vencido;

    // Constructores
    public PrestamoDTO() {}

    public PrestamoDTO(Prestamo prestamo) {
        try {
            this.id = prestamo.getId();

            // Evitar NullPointerException
            if (prestamo.getUsuario() != null) {
                this.usuarioId = prestamo.getUsuario().getId();
                this.usuarioNombre = prestamo.getUsuario().getNombre();
            }

            if (prestamo.getLibro() != null) {
                this.libroId = prestamo.getLibro().getId();
                this.libroTitulo = prestamo.getLibro().getTitulo();
            }

            this.fechaPrestamo = prestamo.getFechaPrestamo();
            this.fechaDevolucionEsperada = prestamo.getFechaDevolucionEsperada();
            this.fechaDevolucionReal = prestamo.getFechaDevolucionReal();
            this.estado = prestamo.getEstado() != null ? prestamo.getEstado().name() : "ACTIVO";

            // Calcula si está vencido
            this.vencido = prestamo.getEstado() != null &&
                    prestamo.getEstado().name().equals("ACTIVO") &&
                    prestamo.getFechaDevolucionEsperada() != null &&
                    LocalDateTime.now().isAfter(prestamo.getFechaDevolucionEsperada());
        } catch (Exception e) {
            System.err.println("Error en PrestamoDTO constructor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public Long getLibroId() { return libroId; }
    public void setLibroId(Long libroId) { this.libroId = libroId; }

    public String getLibroTitulo() { return libroTitulo; }
    public void setLibroTitulo(String libroTitulo) { this.libroTitulo = libroTitulo; }

    public LocalDateTime getFechaPrestamo() { return fechaPrestamo; }
    public void setFechaPrestamo(LocalDateTime fechaPrestamo) { this.fechaPrestamo = fechaPrestamo; }

    public LocalDateTime getFechaDevolucionEsperada() { return fechaDevolucionEsperada; }
    public void setFechaDevolucionEsperada(LocalDateTime fechaDevolucionEsperada) {
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
    }

    public LocalDateTime getFechaDevolucionReal() { return fechaDevolucionReal; }
    public void setFechaDevolucionReal(LocalDateTime fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Boolean getVencido() { return vencido; }
    public void setVencido(Boolean vencido) { this.vencido = vencido; }
}