package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
import org.bson.types.ObjectId;
import java.time.LocalDateTime;
import java.util.List;

@MongoEntity(collection = "payment_notifications")
public class PaymentNotification extends PanacheMongoEntity {
    
    @NotBlank(message = "El ID es obligatorio")
    public String paymentId;
    
    public List<ObjectId> details; // Referencias a PaymentNotificationDetail
    
    @NotBlank(message = "El mensaje es obligatorio")
    public String message;
    
    @NotBlank(message = "El estado es obligatorio")
    public String status;
    
    public LocalDateTime sentAt;
    
    public LocalDateTime dueDate;
    
    public ObjectId userId; // Referencia a User
    
    @NotBlank(message = "El nombre es obligatorio")
    public String name;
    
    // Constructor por defecto
    public PaymentNotification() {}
    
    // Constructor con parámetros
    public PaymentNotification(String paymentId, String message, String status, String name) {
        this.paymentId = paymentId;
        this.message = message;
        this.status = status;
        this.name = name;
        this.sentAt = LocalDateTime.now();
    }
}
