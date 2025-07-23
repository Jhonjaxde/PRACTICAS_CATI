package com.notificaciones.model;

import io.quarkus.mongodb.panache.common.MongoEntity;
import io.quarkus.mongodb.panache.PanacheMongoEntity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
//import org.bson.types.ObjectId;

@MongoEntity(collection = "users")
public class User extends PanacheMongoEntity {
    
    @NotBlank(message = "El ID de usuario es obligatorio")
    public String userId;
    
    @NotBlank(message = "El nombre de usuario es obligatorio")
    public String username;
    
    @Email(message = "El email debe ser válido")
    public String email;
    
    public String firstName;
    
    public String lastName;
    
    public Boolean active = true;
    
    // Constructor por defecto
    public User() {}
    
    // Constructor con parámetros
    public User(String userId, String username, String email) {
        this.userId = userId;
        this.username = username;
        this.email = email;
    }
    
    public User(String userId, String username, String email, String firstName, String lastName) {
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }
}
