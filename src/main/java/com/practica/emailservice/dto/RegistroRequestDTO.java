package com.practica.emailservice.dto;

import lombok.Data;

/**
 * DTO que recibe el endpoint POST /api/registro
 */
@Data
public class RegistroRequestDTO {

    private String nombre;
    private String apellido;
    private String email;
    private String usuario;

}
