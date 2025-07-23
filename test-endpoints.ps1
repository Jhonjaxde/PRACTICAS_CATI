# Script para probar todos los endpoints del microservicio de notificaciones

Write-Host "=== TESTING ENDPOINTS MICROSERVICIO NOTIFICACIONES ===" -ForegroundColor Green

$baseUrl = "http://localhost:9090"
$headers = @{
    "Content-Type" = "application/json"
    "Accept" = "application/json"
}

# Función para hacer peticiones HTTP
function Test-Endpoint {
    param(
        [string]$Method,
        [string]$Url,
        [string]$Description,
        [string]$Body = $null
    )
    
    Write-Host "`n--- $Description ---" -ForegroundColor Yellow
    Write-Host "Method: $Method" -ForegroundColor Cyan
    Write-Host "URL: $Url" -ForegroundColor Cyan
    
    try {
        if ($Body) {
            Write-Host "Body: $Body" -ForegroundColor Cyan
            $response = Invoke-WebRequest -Uri $Url -Method $Method -Headers $headers -Body $Body -TimeoutSec 10
        } else {
            $response = Invoke-WebRequest -Uri $Url -Method $Method -Headers $headers -TimeoutSec 10
        }
        
        Write-Host "Status: $($response.StatusCode) $($response.StatusDescription)" -ForegroundColor Green
        Write-Host "Response: $($response.Content)" -ForegroundColor White
        return $true
    }
    catch {
        Write-Host "Error: $($_.Exception.Message)" -ForegroundColor Red
        return $false
    }
}

# 1. Verificar que el servidor está funcionando
Write-Host "`n=== 1. VERIFICACIÓN DEL SERVIDOR ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/" -Description "Root endpoint (esperando 404)"

# 2. Verificación de API funcionando
Write-Host "`n=== 2. VERIFICACIÓN DE API ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/stats" -Description "Estadísticas (health check alternativo)"

# 3. Documentación API
Write-Host "`n=== 3. DOCUMENTACIÓN API ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/q/openapi" -Description "OpenAPI specification"
Test-Endpoint -Method "GET" -Url "$baseUrl/swagger" -Description "Swagger UI (esperando HTML)"

# 4. Listar usuarios
Write-Host "`n=== 4. LISTAR USUARIOS ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/users" -Description "Obtener todos los usuarios"

# 5. Listar notificaciones
Write-Host "`n=== 5. LISTAR NOTIFICACIONES ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/notifications" -Description "Obtener todas las notificaciones"

# 6. Crear nueva notificación
Write-Host "`n=== 6. CREAR NOTIFICACIÓN ===" -ForegroundColor Magenta
$nuevaNotificacion = @{
    destinatario = "test@example.com"
    asunto = "Prueba de endpoint"
    mensaje = "Este es un mensaje de prueba creado desde PowerShell"
    tipo = "EMAIL"
} | ConvertTo-Json

$created = Test-Endpoint -Method "POST" -Url "$baseUrl/api/notifications" -Description "Crear nueva notificación" -Body $nuevaNotificacion

# 7. Buscar notificaciones por estado
Write-Host "`n=== 7. BUSCAR POR ESTADO ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/notifications/estado/PENDIENTE" -Description "Buscar por estado PENDIENTE"
Test-Endpoint -Method "GET" -Url "$baseUrl/api/notifications/estado/ENVIADO" -Description "Buscar por estado ENVIADO"

# 8. Buscar notificaciones por tipo
Write-Host "`n=== 8. BUSCAR POR TIPO ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/notifications/tipo/EMAIL" -Description "Buscar por tipo EMAIL"
Test-Endpoint -Method "GET" -Url "$baseUrl/api/notifications/tipo/SMS" -Description "Buscar por tipo SMS"

# 9. Estadísticas
Write-Host "`n=== 9. ESTADÍSTICAS ===" -ForegroundColor Magenta
Test-Endpoint -Method "GET" -Url "$baseUrl/api/stats" -Description "Obtener estadísticas"

# 10. Crear usuario
Write-Host "`n=== 10. CREAR USUARIO ===" -ForegroundColor Magenta
$nuevoUsuario = @{
    userId = "user123"
    username = "testuser"
    email = "testuser@example.com"
    firstName = "Test"
    lastName = "User"
    active = $true
} | ConvertTo-Json

Test-Endpoint -Method "POST" -Url "$baseUrl/api/users" -Description "Crear nuevo usuario" -Body $nuevoUsuario

# 11. Probar endpoints con datos inválidos
Write-Host "`n=== 11. VALIDACIÓN DE DATOS ===" -ForegroundColor Magenta
$notificacionInvalida = @{
    destinatario = "email-invalido"
    asunto = ""
    mensaje = ""
    tipo = "TIPO_INEXISTENTE"
} | ConvertTo-Json

Test-Endpoint -Method "POST" -Url "$baseUrl/api/notifications" -Description "Crear notificación con datos inválidos (esperando error 400)" -Body $notificacionInvalida

Write-Host "`n=== TESTING COMPLETADO ===" -ForegroundColor Green
Write-Host "Para acceder a Swagger UI: http://localhost:8080/swagger" -ForegroundColor Cyan
Write-Host "Para ver la documentación OpenAPI: http://localhost:8080/q/openapi" -ForegroundColor Cyan
