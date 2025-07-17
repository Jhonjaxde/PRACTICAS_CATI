package com.notificaciones.repository;

import com.notificaciones.model.Notification;
import com.notificaciones.model.EstadoNotificacion;
import com.notificaciones.model.TipoNotificacion;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class NotificationRepository implements PanacheMongoRepository<Notification> {
    
    public List<Notification> findByEstado(EstadoNotificacion estado) {
        return list("estado", estado);
    }
    
    public List<Notification> findByTipo(TipoNotificacion tipo) {
        return list("tipo", tipo);
    }
    
    public List<Notification> findByDestinatario(String destinatario) {
        return list("destinatario", destinatario);
    }
    
    public List<Notification> findPendientes() {
        return list("estado", EstadoNotificacion.PENDIENTE);
    }
    
    public List<Notification> findByEstadoAndTipo(EstadoNotificacion estado, TipoNotificacion tipo) {
        return list("estado = ?1 and tipo = ?2", estado, tipo);
    }
}
