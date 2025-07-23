# Microservicio de Notificaciones

Un microservicio desarrollado con Quarkus y Kotlin para la gestión y envío de notificaciones.

## Características

- **Framework**: Quarkus 3.6.4
- **Lenguaje**: Java
- **Build Tool**: Gradle
- **Base de Datos**: MongoDB
- **Documentación API**: OpenAPI/Swagger
- **Tipos de Notificación**: EMAIL, SMS, PUSH, WEBHOOK
- **Estados**: PENDIENTE, ENVIADO, ERROR, CANCELADO

## Arquitectura

El microservicio está estructurado en capas:

- **Controller Layer**: Endpoints REST (`NoSQLResource`)
- **Repository Layer**: Acceso a datos con Panache (`NotificationRepository`, `UserRepository`, `PaymentNotificationRepository`, `NotificationDetailRepository`)
- **Model Layer**: Entidades (`Notification`, `User`, `PaymentNotification`, `NotificationDetail`)

## Endpoints Principales

### 🧑‍💼 Gestión de Usuarios
```http
POST   /api/users                          # Crear usuario
GET    /api/users                          # Listar usuarios
GET    /api/users/{id}                     # Obtener usuario por ID
GET    /api/users/username/{username}      # Buscar usuario por username
```

### 📬 Gestión de Notificaciones
```http
POST   /api/notifications                  # Crear notificación
GET    /api/notifications                  # Listar notificaciones
GET    /api/notifications/{id}             # Obtener notificación por ID
GET    /api/notifications/estado/{estado}  # Buscar por estado (PENDIENTE, ENVIADO, ERROR, CANCELADO)
GET    /api/notifications/tipo/{tipo}      # Buscar por tipo (EMAIL, SMS, PUSH, WEBHOOK)
```

### 💳 Notificaciones de Pago
```http
POST   /api/payment-notifications          # Crear notificación de pago
GET    /api/payment-notifications          # Listar notificaciones de pago
GET    /api/payment-notifications/status/{status}  # Buscar por estado
```

### 📋 Detalles de Notificación
```http
POST   /api/notification-details           # Crear detalle de notificación
GET    /api/notification-details           # Listar detalles
GET    /api/notification-details/user/{userId}      # Obtener detalles por usuario
GET    /api/notification-details/user/{userId}/unread  # Notificaciones no leídas por usuario
```

### 📊 Estadísticas
```http
GET    /api/stats                          # Obtener estadísticas generales
```

## Configuración

### Base de Datos
El proyecto está configurado para usar MongoDB. Puedes usar Docker Compose:

```yaml
version: '3.8'
services:
  mongodb:
    image: mongo:7.0
    container_name: notificaciones-mongodb
    restart: always
    ports:
      - "27017:27017"
    environment:
      MONGO_INITDB_DATABASE: notificaciones_db
    volumes:
      - mongodb_data:/data/db

  mongo-express:
    image: mongo-express:1.0.2
    container_name: notificaciones-mongo-express
    restart: always
    ports:
      - "8090:8081"
    environment:
      ME_CONFIG_MONGODB_SERVER: mongodb
      ME_CONFIG_BASICAUTH_USERNAME: admin
      ME_CONFIG_BASICAUTH_PASSWORD: admin123
    depends_on:
      - mongodb

volumes:
  mongodb_data:
```

## Comandos de Desarrollo

### 1. Iniciar la base de datos MongoDB
```powershell
# Iniciar MongoDB con Docker Compose
docker-compose up -d mongodb mongo-express
```

### 2. Verificar que MongoDB esté ejecutándose
```powershell
# Verificar contenedores
docker ps

# Acceder a Mongo Express (interfaz web)
# http://localhost:8090 (admin/admin123)
```

### 3. Ejecutar el microservicio en modo desarrollo
```powershell
# Si hay problemas con archivos bloqueados, primero limpiar:
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue
Remove-Item -Path "build" -Recurse -Force -ErrorAction SilentlyContinue

# Ejecutar en modo desarrollo
./gradlew quarkusDev
```

### 4. Verificar que el servicio esté funcionando
```powershell
# Probar endpoint de estadísticas (usado como health check)
curl http://localhost:9090/api/stats

# Probar endpoint básico
curl http://localhost:9090/api/users

# Ejecutar script de pruebas completo
./test-endpoints.ps1
```

### Ejecutar tests
```powershell
./gradlew test
```

### Compilar
```powershell
./gradlew build
```

### Crear imagen nativa
```powershell
./gradlew build -Dquarkus.package.type=native
```

## Documentación API

Una vez que el servicio esté ejecutándose, puedes acceder a:

- **Swagger UI**: http://localhost:9090/swagger
- **OpenAPI Schema**: http://localhost:9090/q/openapi
- **Frontend Demo**: `frontend-example.html` (archivo local)

## Monitoreo

- **Estado de la API**: http://localhost:9090/api/stats (usado como health check)
- **Swagger UI**: http://localhost:9090/swagger

## Ejemplo de Uso

### Crear un usuario:
```powershell
curl -X POST http://localhost:9090/api/users `
  -H "Content-Type: application/json" `
  -d '{
    "name": "Juan Pérez",
    "email": "juan@example.com",
    "active": true
  }'
```

### Crear una notificación:
```powershell
curl -X POST http://localhost:9090/api/notifications `
  -H "Content-Type: application/json" `
  -d '{
    "destinatario": "usuario@example.com",
    "asunto": "Bienvenido",
    "mensaje": "Gracias por registrarte",
    "tipo": "EMAIL"
  }'
```

### Obtener estadísticas:
```powershell
curl http://localhost:9090/api/stats
```

### Buscar notificaciones por estado:
```powershell
curl http://localhost:9090/api/notifications/estado/PENDIENTE
```

### Listar usuarios:
```powershell
curl http://localhost:9090/api/users
```

## Configuración del Entorno

El archivo `application.properties` contiene todas las configuraciones necesarias. Para producción, considera usar variables de entorno o un sistema de configuración externo.

## Tecnologías Utilizadas

- **Quarkus**: Framework Java nativo en la nube
- **Java**: Lenguaje de programación principal
- **MongoDB**: Base de datos NoSQL
- **Hibernate ORM with Panache**: ORM simplificado para MongoDB
- **RESTEasy Reactive**: Framework REST reactivo
- **SmallRye OpenAPI**: Documentación automática de API
- **Hibernate Validator**: Validación de datos
- **Docker**: Contenedorización de MongoDB
- **Mongo Express**: Interfaz web para MongoDB

## Inicio Rápido

1. **Clonar el repositorio**
2. **Iniciar MongoDB**: `docker-compose up -d`
3. **Ejecutar el microservicio**: `./gradlew quarkusDev`
4. **Verificar funcionamiento**: Acceder a http://localhost:9090/swagger
5. **Probar endpoints**: Ejecutar `./test-endpoints.ps1`
6. **Demo Frontend**: Abrir `frontend-example.html` en el navegador

## Frontend de Ejemplo

El archivo `frontend-example.html` proporciona una interfaz web completa para interactuar con el microservicio:

### 🌟 **Características del Frontend:**
- **Interfaz moderna** con diseño responsive
- **Gestión de usuarios** (crear, listar)
- **Gestión de notificaciones** (crear, filtrar por estado/tipo)
- **Visualización de estadísticas** en tiempo real
- **Monitor de estado de la API**
- **Área de respuesta** para ver resultados JSON

### 🚀 **Cómo usar el Frontend:**
1. Asegúrate de que el microservicio esté ejecutándose en `http://localhost:9090`
2. Abre `frontend-example.html` en tu navegador
3. El frontend verificará automáticamente la conexión con la API
4. Usa los formularios para crear usuarios y notificaciones
5. Los botones te permiten consultar diferentes endpoints
6. Las respuestas se muestran en tiempo real en el área inferior

### 📱 **Funcionalidades Disponibles:**
- ✅ Crear y listar usuarios
- ✅ Crear notificaciones (Email, SMS, Push, Webhook)
- ✅ Filtrar notificaciones por estado (PENDIENTE, ENVIADO, ERROR, CANCELADO)
- ✅ Filtrar notificaciones por tipo
- ✅ Ver estadísticas generales del sistema
- ✅ Monitoreo del estado de la API

## Solución de Problemas Comunes

### Error "Unable to delete directory 'build'"
```powershell
# Detener procesos Java
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue

# Limpiar directorio build
Remove-Item -Path "build" -Recurse -Force -ErrorAction SilentlyContinue

# Intentar nuevamente
./gradlew quarkusDev
```

### MongoDB no se conecta
```powershell
# Verificar que Docker esté ejecutándose
docker ps

# Reiniciar contenedores
docker-compose down
docker-compose up -d
```
