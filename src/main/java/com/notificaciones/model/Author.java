package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;

@MongoEntity(collection = "authors")
public class Author extends PanacheMongoEntity {
    
    @NotBlank(message = "El ID de autor es obligatorio")
    public String authorId;
    
    @NotBlank(message = "El nombre es obligatorio")
    public String name;
    
    public String email;
    
    public String role;
    
    public Boolean active = true;
    
    // Constructor por defecto
    public Author() {}
    
    // Constructor con parámetros
    public Author(String authorId, String name) {
        this.authorId = authorId;
        this.name = name;
        this.active = true;
    }
    
    // Constructor completo
    public Author(String authorId, String name, String email, String role) {
        this.authorId = authorId;
        this.name = name;
        this.email = email;
        this.role = role;
        this.active = true;
    }
}
