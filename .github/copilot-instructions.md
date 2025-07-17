<!-- Use this file to provide workspace-specific custom instructions to Copilot. For more details, visit https://code.visualstudio.com/docs/copilot/copilot-customization#_use-a-githubcopilotinstructionsmd-file -->

# Instrucciones para el Microservicio de Notificaciones

Este es un proyecto de microservicio desarrollado con Quarkus y Kotlin para la gestión de notificaciones.

## Arquitectura del Proyecto

- **Framework**: Quarkus 3.6.4 con Kotlin
- **Build Tool**: Gradle Kotlin DSL
- **Base de Datos**: PostgreSQL con Hibernate ORM Panache
- **API**: RESTEasy Reactive con documentación OpenAPI/Swagger

## Estructura de Capas

1. **Resource Layer** (`com.notificaciones.resource`): Endpoints REST
2. **Service Layer** (`com.notificaciones.service`): Lógica de negocio
3. **Repository Layer** (`com.notificaciones.repository`): Acceso a datos con Panache
4. **Model Layer** (`com.notificaciones.model`): Entidades JPA
5. **DTO Layer** (`com.notificaciones.dto`): Objetos de transferencia de datos

## Convenciones de Código

- Usar Kotlin como lenguaje principal
- Aplicar data classes para DTOs
- Usar anotaciones de validación Jakarta
- Implementar logging con JBoss Logging
- Seguir principios REST para endpoints
- Usar transacciones declarativas con `@Transactional`

## Patrones Implementados

- Repository Pattern con Panache
- DTO Pattern para transferencia de datos
- Enum para estados y tipos
- Inyección de dependencias con CDI
- Manejo de errores con try-catch y responses HTTP apropiados

## Testing

- Usar JUnit 5 con `@QuarkusTest`
- RestAssured para testing de endpoints
- Cobertura de casos positivos y negativos
- Datos de prueba en `import.sql`

## Características del Dominio

- **Tipos de Notificación**: EMAIL, SMS, PUSH, WEBHOOK
- **Estados**: PENDIENTE, ENVIADO, ERROR, CANCELADO
- **Campos principales**: destinatario, asunto, mensaje, tipo, estado, fechas, intentos

Al generar código, considera estas convenciones y la arquitectura existente.
