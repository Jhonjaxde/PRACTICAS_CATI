# Microservicio de Notificaciones

Un microservicio desarrollado con Quarkus y Kotlin para la gestión y envío de notificaciones.

## Características

- **Framework**: Quarkus 3.6.4
- **Lenguaje**: Kotlin
- **Build Tool**: Gradle Kotlin DSL
- **Base de Datos**: PostgreSQL
- **Documentación API**: OpenAPI/Swagger
- **Tipos de Notificación**: Email, SMS, Push, Webhook
- **Estados**: Pendiente, Enviado, Error, Cancelado

## Arquitectura

El microservicio está estructurado en capas:

- **Resource Layer**: Endpoints REST (`NotificacionResource`)
- **Service Layer**: Lógica de negocio (`NotificacionService`, `EmailService`)
- **Repository Layer**: Acceso a datos (`NotificacionRepository`)
- **Model Layer**: Entidades y DTOs (`Notificacion`, `NotificacionRequest`, `NotificacionResponse`)

## Endpoints Principales

### Crear Notificación
```
POST /api/notificaciones
```

### Listar Notificaciones
```
GET /api/notificaciones
```

### Obtener Notificación por ID
```
GET /api/notificaciones/{id}
```

### Enviar Notificación
```
POST /api/notificaciones/{id}/enviar
```

### Filtrar por Estado
```
GET /api/notificaciones/estado/{estado}
```

### Filtrar por Tipo
```
GET /api/notificaciones/tipo/{tipo}
```

### Procesar Pendientes
```
POST /api/notificaciones/procesar-pendientes
```

## Configuración

### Base de Datos
El proyecto está configurado para usar PostgreSQL. Puedes usar Docker Compose:

```yaml
version: '3.8'
services:
  postgres:
    image: postgres:15
    environment:
      POSTGRES_DB: notificaciones_db
      POSTGRES_USER: notificaciones_user
      POSTGRES_PASSWORD: notificaciones_pass
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

volumes:
  postgres_data:
```

## Comandos de Desarrollo

### Ejecutar en modo desarrollo
```bash
./gradlew quarkusDev
```

### Ejecutar tests
```bash
./gradlew test
```

### Compilar
```bash
./gradlew build
```

### Crear imagen nativa
```bash
./gradlew build -Dquarkus.package.type=native
```

## Documentación API

Una vez que el servicio esté ejecutándose, puedes acceder a:

- **Swagger UI**: http://localhost:8080/swagger
- **OpenAPI Schema**: http://localhost:8080/swagger-ui

## Monitoreo

- **Health Check**: http://localhost:8080/health
- **Métricas**: http://localhost:8080/metrics

## Ejemplo de Uso

### Crear una notificación email:
```bash
curl -X POST http://localhost:8080/api/notificaciones \
  -H "Content-Type: application/json" \
  -d '{
    "destinatario": "usuario@example.com",
    "asunto": "Bienvenido",
    "mensaje": "Gracias por registrarte",
    "tipo": "EMAIL"
  }'
```

### Enviar notificación:
```bash
curl -X POST http://localhost:8080/api/notificaciones/1/enviar
```

## Configuración del Entorno

El archivo `application.properties` contiene todas las configuraciones necesarias. Para producción, considera usar variables de entorno o un sistema de configuración externo.

## Tecnologías Utilizadas

- **Quarkus**: Framework Java nativo en la nube
- **Kotlin**: Lenguaje de programación
- **Hibernate ORM with Panache**: ORM simplificado
- **RESTEasy Reactive**: Framework REST reactivo
- **PostgreSQL**: Base de datos relacional
- **SmallRye OpenAPI**: Documentación automática de API
- **Hibernate Validator**: Validación de datos
