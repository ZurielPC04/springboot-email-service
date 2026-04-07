# Email Service — Spring Boot + Thymeleaf

Práctica: Envío de correos electrónicos con plantilla HTML desde un endpoint REST.

---

## Estructura del proyecto

```
email-service/
├── pom.xml
└── src/main/
    ├── java/com/practica/emailservice/
    │   ├── EmailServiceApplication.java       ← Clase principal
    │   ├── controller/
    │   │   └── RegistroController.java        ← Endpoint POST /api/registro
    │   ├── service/
    │   │   └── EmailService.java              ← Lógica de envío con Thymeleaf
    │   └── dto/
    │       ├── RegistroRequestDTO.java        ← Datos de entrada del endpoint
    │       └── RespuestaDTO.java              ← Respuesta estándar
    └── resources/
        ├── application.properties             ← Configuración SMTP
        └── templates/
            └── correo-bienvenida.html         ← Plantilla HTML (Thymeleaf)
```

---

## Configuración antes de ejecutar

### 1. Obtener una App Password de Gmail

1. Ve a [myaccount.google.com](https://myaccount.google.com)
2. Seguridad → Verificación en 2 pasos (debe estar activa)
3. Seguridad → **Contraseñas de aplicaciones**
4. Selecciona "Correo" y "Otro (nombre personalizado)"
5. Copia la contraseña de 16 caracteres generada

### 2. Editar `application.properties`

```properties
spring.mail.username=TU_CORREO@gmail.com
spring.mail.password=xxxx xxxx xxxx xxxx   # App Password de Google
app.email.remitente=TU_CORREO@gmail.com
app.nombre=Mi Aplicación
```

---

## Ejecutar el proyecto

```bash
mvn spring-boot:run
```

El servidor inicia en `http://localhost:8080`

---

## Probar el endpoint

### GET /api/ping — verificar servidor
```bash
curl http://localhost:8080/api/ping
```

### POST /api/registro — registrar usuario y enviar correo

**Con curl:**
```bash
curl -X POST http://localhost:8080/api/registro \
  -H "Content-Type: application/json" \
  -d '{
    "nombre":   "Juan",
    "apellido": "Pérez",
    "email":    "juan@ejemplo.com",
    "usuario":  "jperez"
  }'
```

**Con Postman:**
- Método: `POST`
- URL: `http://localhost:8080/api/registro`
- Body → raw → JSON:
```json
{
  "nombre":   "Juan",
  "apellido": "Pérez",
  "email":    "juan@ejemplo.com",
  "usuario":  "jperez"
}
```

### Respuesta esperada (éxito):
```json
{
  "exito": true,
  "mensaje": "Usuario registrado. Correo de bienvenida enviado a: juan@ejemplo.com"
}
```

---

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Spring Boot 3.2 | Framework principal |
| Spring Mail | Envío SMTP |
| Thymeleaf | Motor de plantillas HTML |
| Lombok | Reducir boilerplate (getters, constructores) |
| Gmail SMTP | Servidor de correo |

---

## Flujo del endpoint

```
POST /api/registro
       │
       ▼
RegistroController
  recibe el JSON (RegistroRequestDTO)
       │
       ▼
EmailService
  1. Carga variables en el Context de Thymeleaf
  2. Procesa la plantilla correo-bienvenida.html
  3. Crea MimeMessage con el HTML generado
  4. Envía via JavaMailSender (SMTP Gmail)
       │
       ▼
Respuesta JSON (RespuestaDTO)
```
