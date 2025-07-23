package com.notificaciones.controller;

import io.quarkus.test.junit.QuarkusTestProfile;
import java.util.Map;

public class SimpleTestProfile implements QuarkusTestProfile {
    @Override
    public Map<String, String> getConfigOverrides() {
        return Map.of(
            "quarkus.http.port", "8085",
            "quarkus.mongodb.connection-string", "mongodb://localhost:27017",
            "quarkus.mongodb.database", "notificaciones_test_db",
            "quarkus.log.level", "INFO"
        );
    }
}
