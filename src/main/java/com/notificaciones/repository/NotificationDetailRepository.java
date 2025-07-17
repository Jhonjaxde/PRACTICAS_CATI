package com.notificaciones.repository;

import com.notificaciones.model.NotificationDetail;
import io.quarkus.mongodb.panache.PanacheMongoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.bson.types.ObjectId;

import java.util.List;

@ApplicationScoped
public class NotificationDetailRepository implements PanacheMongoRepository<NotificationDetail> {
    
    public List<NotificationDetail> findByUser(ObjectId userId) {
        return list("user", userId);
    }
    
    public List<NotificationDetail> findByAuthor(ObjectId authorId) {
        return list("author", authorId);
    }
    
    public List<NotificationDetail> findUnreadByUser(ObjectId userId) {
        return list("user = ?1 and read = false", userId);
    }
    
    public List<NotificationDetail> findPinnedByUser(ObjectId userId) {
        return list("user = ?1 and pinned = true", userId);
    }
    
    public List<NotificationDetail> findArchivedByUser(ObjectId userId) {
        return list("user = ?1 and archived = true", userId);
    }
    
    public long countUnreadByUser(ObjectId userId) {
        return count("user = ?1 and read = false", userId);
    }
}
