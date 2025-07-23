package com.notificaciones.controller;

import com.notificaciones.model.*;
import com.notificaciones.repository.*;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Path("/api")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "NoSQL Microservice", description = "API para gestion de entidades NoSQL")
public class NoSQLResource {
    
    @Inject
    NotificationRepository notificationRepository;
    
    @Inject
    PaymentNotificationRepository paymentNotificationRepository;
    
    @Inject
    UserRepository userRepository;
    
    @Inject
    NotificationDetailRepository notificationDetailRepository;
    
    // === USERS ===
    @POST
    @Path("/users")
    @Operation(summary = "Crear usuario")
    public Response createUser(User user) {
        userRepository.persist(user);
        return Response.status(Response.Status.CREATED).entity(user).build();
    }
    
    @GET
    @Path("/users")
    @Operation(summary = "Listar usuarios")
    public List<User> getUsers() {
        return userRepository.listAll();
    }
    
    @GET
    @Path("/users/{id}")
    @Operation(summary = "Obtener usuario por ID")
    public Response getUser(@PathParam("id") String id) {
        User user = userRepository.findById(new ObjectId(id));
        return user != null ? Response.ok(user).build() : Response.status(404).build();
    }
    
    @GET
    @Path("/users/username/{username}")
    @Operation(summary = "Buscar usuario por username")
    public Response getUserByUsername(@PathParam("username") String username) {
        return userRepository.findByUsername(username)
            .map(user -> Response.ok(user).build())
            .orElse(Response.status(404).build());
    }
    
    // === NOTIFICATIONS ===
    @POST
    @Path("/notifications")
    @Operation(summary = "Crear notificacion")
    public Response createNotification(Notification notification) {
        notificationRepository.persist(notification);
        return Response.status(Response.Status.CREATED).entity(notification).build();
    }
    
    @GET
    @Path("/notifications")
    @Operation(summary = "Listar notificaciones")
    public List<Notification> getNotifications() {
        return notificationRepository.listAll();
    }
    
    @GET
    @Path("/notifications/{id}")
    @Operation(summary = "Obtener notificacion por ID")
    public Response getNotification(@PathParam("id") String id) {
        Notification notification = notificationRepository.findById(new ObjectId(id));
        return notification != null ? Response.ok(notification).build() : Response.status(404).build();
    }
    
    @GET
    @Path("/notifications/estado/{estado}")
    @Operation(summary = "Buscar notificaciones por estado")
    public List<Notification> getNotificationsByEstado(@PathParam("estado") EstadoNotificacion estado) {
        return notificationRepository.findByEstado(estado);
    }
    
    @GET
    @Path("/notifications/tipo/{tipo}")
    @Operation(summary = "Buscar notificaciones por tipo")
    public List<Notification> getNotificationsByTipo(@PathParam("tipo") TipoNotificacion tipo) {
        return notificationRepository.findByTipo(tipo);
    }
    
    // === PAYMENT NOTIFICATIONS ===
    @POST
    @Path("/payment-notifications")
    @Operation(summary = "Crear notificacion de pago")
    public Response createPaymentNotification(PaymentNotification paymentNotification) {
        paymentNotificationRepository.persist(paymentNotification);
        return Response.status(Response.Status.CREATED).entity(paymentNotification).build();
    }
    
    @GET
    @Path("/payment-notifications")
    @Operation(summary = "Listar notificaciones de pago")
    public List<PaymentNotification> getPaymentNotifications() {
        return paymentNotificationRepository.listAll();
    }
    
    @GET
    @Path("/payment-notifications/status/{status}")
    @Operation(summary = "Buscar notificaciones de pago por estado")
    public List<PaymentNotification> getPaymentNotificationsByStatus(@PathParam("status") String status) {
        return paymentNotificationRepository.findByStatus(status);
    }
    
    // === NOTIFICATION DETAILS ===
    @POST
    @Path("/notification-details")
    @Operation(summary = "Crear detalle de notificacion")
    public Response createNotificationDetail(NotificationDetail detail) {
        notificationDetailRepository.persist(detail);
        return Response.status(Response.Status.CREATED).entity(detail).build();
    }
    
    @GET
    @Path("/notification-details")
    @Operation(summary = "Listar detalles de notificacion")
    public List<NotificationDetail> getNotificationDetails() {
        return notificationDetailRepository.listAll();
    }
    
    @GET
    @Path("/notification-details/user/{userId}")
    @Operation(summary = "Obtener detalles por usuario")
    public List<NotificationDetail> getNotificationDetailsByUser(@PathParam("userId") String userId) {
        return notificationDetailRepository.findByUser(new ObjectId(userId));
    }
    
    @GET
    @Path("/notification-details/user/{userId}/unread")
    @Operation(summary = "Obtener notificaciones no leidas por usuario")
    public List<NotificationDetail> getUnreadNotificationsByUser(@PathParam("userId") String userId) {
        return notificationDetailRepository.findUnreadByUser(new ObjectId(userId));
    }
    
    // === STATISTICS ===
    @GET
    @Path("/stats")
    @Operation(summary = "Obtener estadisticas generales")
    public Map<String, Object> getStats() {
        return Map.of(
            "totalUsers", userRepository.count(),
            "totalNotifications", notificationRepository.count(),
            "totalPaymentNotifications", paymentNotificationRepository.count(),
            "totalNotificationDetails", notificationDetailRepository.count(),
            "pendingNotifications", notificationRepository.count("estado", EstadoNotificacion.PENDIENTE),
            "sentNotifications", notificationRepository.count("estado", EstadoNotificacion.ENVIADO),
            "timestamp", LocalDateTime.now()
        );
    }
}
