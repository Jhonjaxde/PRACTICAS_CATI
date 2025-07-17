package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;
import org.bson.types.ObjectId;
import java.time.LocalDateTime;
import java.util.List;

@MongoEntity(collection = "payment_notification_details")
public class PaymentNotificationDetail extends PanacheMongoEntity {
    
    @NotBlank(message = "El ID es obligatorio")
    public String detailId;
    
    public String userPrivilege;
    
    public LocalDateTime readAt;
    
    public Boolean pinned = false;
    
    public List<ObjectId> readList; // Lista de usuarios que leyeron
    
    // Constructor por defecto
    public PaymentNotificationDetail() {}
    
    // Constructor con parámetros
    public PaymentNotificationDetail(String detailId, String userPrivilege) {
        this.detailId = detailId;
        this.userPrivilege = userPrivilege;
        this.pinned = false;
    }
}
