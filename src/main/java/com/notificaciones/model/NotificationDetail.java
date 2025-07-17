package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;
import org.bson.types.ObjectId;
import java.time.LocalDateTime;

@MongoEntity(collection = "notification_details")
public class NotificationDetail extends PanacheMongoEntity {
    
    @NotBlank(message = "El ID es obligatorio")
    public String detailId;
    
    public ObjectId user; // Referencia a User
    
    public ObjectId author; // Referencia a Author
    
    public LocalDateTime readAt;
    
    public Boolean read = false;
    
    public Boolean pinned = false;
    
    public Boolean archived = false;
    
    // Constructor por defecto
    public NotificationDetail() {}
    
    // Constructor con parámetros
    public NotificationDetail(String detailId, ObjectId user, ObjectId author) {
        this.detailId = detailId;
        this.user = user;
        this.author = author;
        this.read = false;
        this.pinned = false;
        this.archived = false;
    }
}
