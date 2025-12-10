package com.universidad.biblioteca.dto;

public class JwtAuthenticationResponseDTO {

    private String token;
    private String tipo;
    private Long usuarioId;
    private String email;
    private String nombre;

    // Constructores
    public JwtAuthenticationResponseDTO() {}

    public JwtAuthenticationResponseDTO(String token, Long usuarioId, String email, String nombre) {
        this.token = token;
        this.tipo = "Bearer";
        this.usuarioId = usuarioId;
        this.email = email;
        this.nombre = nombre;
    }

    // Getters y Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
