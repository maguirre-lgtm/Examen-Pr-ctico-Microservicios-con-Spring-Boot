package com.examen.clientes.dto;

import jakarta.validation.constraints.NotNull;

public class ClienteEstadoRequest {

    @NotNull(message = "El estado es obligatorio")
    private Boolean estado;

    public Boolean getEstado() { return estado; }
    public void setEstado(Boolean estado) { this.estado = estado; }
}
