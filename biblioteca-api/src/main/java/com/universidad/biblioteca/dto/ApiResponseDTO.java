package com.universidad.biblioteca.dto;

public class ApiResponseDTO {

    private boolean success;
    private String mensaje;
    private Object data;

    // Constructores
    public ApiResponseDTO() {}

    public ApiResponseDTO(boolean success, String mensaje) {
        this.success = success;
        this.mensaje = mensaje;
    }

    public ApiResponseDTO(boolean success, String mensaje, Object data) {
        this.success = success;
        this.mensaje = mensaje;
        this.data = data;
    }

    // Getters y Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
}