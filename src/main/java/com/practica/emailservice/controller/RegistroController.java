package com.practica.emailservice.controller;

import com.practica.emailservice.dto.RegistroRequestDTO;
import com.practica.emailservice.dto.RespuestaDTO;
import com.practica.emailservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Slf4j
@Tag(name = "Registro", description = "Endpoint para registro de usuarios y envio de correo")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RegistroController {

    private final EmailService emailService;

    /**
     * POST /api/registro
     *
     * Registra un usuario nuevo y le envía un correo de bienvenida
     * con una plantilla HTML renderizada por Thymeleaf.
     *
     * Ejemplo de body JSON:
     * {
     * "nombre": "Juan",
     * "apellido": "Pérez",
     * "email": "juan@ejemplo.com",
     * "usuario": "jperez"
     * }
     */
    @Operation(summary = "Registrar usuario", description = "Registra un usuario y envia correo de bienvenida con plantilla HTML")
    @PostMapping("/registro")
    public ResponseEntity<RespuestaDTO> registrarUsuario(@RequestBody RegistroRequestDTO dto) {

        log.info("Solicitud de registro recibida para: {}", dto.getEmail());

        try {
            // Aquí iría la lógica de guardar en BD (para el proyecto final)
            // Por ahora solo enviamos el correo

            emailService.enviarCorreoBienvenida(dto);

            return ResponseEntity.ok(
                    new RespuestaDTO(true, "Usuario registrado. Correo de bienvenida enviado a: " + dto.getEmail()));

        } catch (Exception e) {
            log.error("Error al enviar correo: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new RespuestaDTO(false, "Error al enviar el correo: " + e.getMessage()));
        }
    }

    /**
     * GET /api/ping
     * Endpoint de prueba rápida para verificar que el servidor está activo.
     */
    @Operation(summary = "Ping", description = "Verifica que el servidor este activo")
    @GetMapping("/ping")
    public ResponseEntity<RespuestaDTO> ping() {
        return ResponseEntity.ok(new RespuestaDTO(true, "Servidor activo ✓"));
    }
}
