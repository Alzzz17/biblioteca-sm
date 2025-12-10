package com.universidad.biblioteca.entity;

public enum RolEnum {
    ADMIN("Administrador del Sistema"),
    USUARIO("Usuario Regular");

    private final String descripcion;

    RolEnum(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}