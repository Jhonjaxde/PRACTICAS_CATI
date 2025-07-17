package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;

@MongoEntity(collection = "intellectual_properties")
public class IntellectualProperty extends PanacheMongoEntity {
    
    @NotBlank(message = "El nombre es obligatorio")
    public String name;
    
    @NotBlank(message = "El estado es obligatorio")
    public String status;
    
    public String description;
    
    public String category;
    
    public Boolean active = true;
    
    // Constructor por defecto
    public IntellectualProperty() {}
    
    // Constructor con parámetros
    public IntellectualProperty(String name, String status) {
        this.name = name;
        this.status = status;
        this.active = true;
    }
    
    // Constructor completo
    public IntellectualProperty(String name, String status, String description, String category) {
        this.name = name;
        this.status = status;
        this.description = description;
        this.category = category;
        this.active = true;
    }
}
