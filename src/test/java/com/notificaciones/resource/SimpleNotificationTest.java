package com.notificaciones.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.junit.TestProfile;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.notNullValue;

@QuarkusTest
@TestProfile(SimpleTestProfile.class)
public class SimpleNotificationTest {

    @Test
    public void testEstadisticas() {
        given()
            .when().get("/api/statistics")
            .then()
            .statusCode(200)
            .body("totalNotifications", notNullValue())
            .body("totalUsers", notNullValue());
    }

    @Test
    public void testListarUsuarios() {
        given()
            .when().get("/api/users")
            .then()
            .statusCode(200);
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
}
