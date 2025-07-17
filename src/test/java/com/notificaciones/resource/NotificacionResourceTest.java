package com.notificaciones.resource;

import com.notificaciones.model.TipoNotificacion;
import com.notificaciones.model.Notification;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
public class NotificacionResourceTest {

    @BeforeEach
    public void setup() {
        // Limpiar la base de datos antes de cada test
        Notification.deleteAll();
    }

    @Test
    public void testCrearNotificacion() {
        Notification notification = new Notification(
            "test@example.com",
            "Test Notification", 
            "Este es un mensaje de prueba",
            TipoNotificacion.EMAIL
        );

        given()
            .contentType(ContentType.JSON)
            .body(notification)
            .when().post("/api/notifications")
            .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("destinatario", is("test@example.com"))
            .body("asunto", is("Test Notification"))
            .body("estado", is("PENDIENTE"));
    }

    @Test
    public void testListarNotificaciones() {
        given()
            .when().get("/api/notifications")
            .then()
            .statusCode(200);
    }

    @Test
    public void testObtenerNotificacionNoExistente() {
        given()
            .when().get("/api/notifications/507f1f77bcf86cd799439011")
            .then()
            .statusCode(404);
    }

    @Test
    public void testCrearUsuario() {
        String userData = """
            {
                "name": "Test User",
                "email": "testuser@example.com",
                "active": true
            }
            """;

        given()
            .contentType(ContentType.JSON)
            .body(userData)
            .when().post("/api/users")
            .then()
            .statusCode(201)
            .body("name", is("Test User"))
            .body("email", is("testuser@example.com"))
            .body("active", is(true));
    }

    @Test
    public void testEstadisticas() {
        given()
            .when().get("/api/statistics")
            .then()
            .statusCode(200)
            .body("totalNotifications", notNullValue())
            .body("totalUsers", notNullValue());
    }
}
