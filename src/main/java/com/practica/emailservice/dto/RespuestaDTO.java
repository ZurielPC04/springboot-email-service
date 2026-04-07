package com.practica.emailservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO de respuesta estándar del API
 */
@Data
@AllArgsConstructor
public class RespuestaDTO {

    private boolean exito;
    private String mensaje;

}
