package com.notificaciones.repository;

import com.notificaciones.model.PaymentNotification;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.bson.types.ObjectId;

import java.util.List;

@ApplicationScoped
public class PaymentNotificationRepository implements PanacheMongoRepository<PaymentNotification> {
    
    public List<PaymentNotification> findByStatus(String status) {
        return list("status", status);
    }
    
    public List<PaymentNotification> findByUserId(ObjectId userId) {
        return list("userId", userId);
    }
    
    public List<PaymentNotification> findByPaymentId(String paymentId) {
        return list("paymentId", paymentId);
    }
    
    public long countByStatus(String status) {
        return count("status", status);
    }
}
