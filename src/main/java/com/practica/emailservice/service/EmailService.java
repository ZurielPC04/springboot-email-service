package com.practica.emailservice.service;

import com.practica.emailservice.dto.RegistroRequestDTO;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailService {

    // JavaMailSender inyectado automáticamente con la config de
    // application.properties
    private final JavaMailSender mailSender;

    // Motor de plantillas Thymeleaf
    private final TemplateEngine templateEngine;

    @Value("${app.email.remitente}")
    private String remitente;

    @Value("${app.nombre}")
    private String nombreApp;

    /**
     * Envía el correo de bienvenida al nuevo usuario registrado.
     *
     * @param dto Datos del usuario recién registrado
     * @throws MessagingException si falla el envío SMTP
     */
    public void enviarCorreoBienvenida(RegistroRequestDTO dto) throws MessagingException {

        // 1. Preparar el contexto con las variables para la plantilla Thymeleaf
        Context contexto = new Context();
        contexto.setVariable("nombre", dto.getNombre());
        contexto.setVariable("apellido", dto.getApellido());
        contexto.setVariable("usuario", dto.getUsuario());
        contexto.setVariable("email", dto.getEmail());
        contexto.setVariable("nombreApp", nombreApp);

        // 2. Procesar la plantilla HTML (resources/templates/correo-bienvenida.html)
        String cuerpoHtml = templateEngine.process("correo-bienvenida", contexto);

        // 3. Construir el mensaje MIME (soporta HTML)
        MimeMessage mensaje = mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");
        helper.setFrom(remitente);
        helper.setTo(dto.getEmail());
        helper.setSubject("¡Bienvenido a " + nombreApp + "!");
        helper.setText(cuerpoHtml, true); // true = es HTML

        // 4. Enviar
        mailSender.send(mensaje);

        log.info("Correo de bienvenida enviado a: {}", dto.getEmail());
    }
}
