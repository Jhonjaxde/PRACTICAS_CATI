package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@MongoEntity(collection = "notifications")
public class Notification extends PanacheMongoEntity {
    
    @NotBlank(message = "El destinatario es obligatorio")
    @Email(message = "El destinatario debe ser un email válido")
    public String destinatario;
    
    @NotBlank(message = "El asunto es obligatorio")
    public String asunto;
    
    @NotBlank(message = "El mensaje es obligatorio")
    public String mensaje;
    
    @NotNull(message = "El tipo de notificación es obligatorio")
    public TipoNotificacion tipo;
    
    public EstadoNotificacion estado = EstadoNotificacion.PENDIENTE;
    
    public LocalDateTime fechaCreacion = LocalDateTime.now();
    
    public LocalDateTime fechaEnvio;
    
    public Integer intentosEnvio = 0;
    
    public String errorMensaje;
    
    // Constructor por defecto (requerido por MongoDB)
    public Notification() {}
    
    // Constructor con parámetros principales
    public Notification(String destinatario, String asunto, String mensaje, TipoNotificacion tipo) {
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.estado = EstadoNotificacion.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
        this.intentosEnvio = 0;
    }
}
