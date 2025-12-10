package com.universidad.biblioteca.entity;


public enum EstadoPrestamo {
    ACTIVO("Préstamo vigente"),
    DEVUELTO("Libro devuelto"),
    VENCIDO("Préstamo vencido");

    private final String descripcion;

    EstadoPrestamo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}