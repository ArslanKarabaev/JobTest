package com.example.jobtest.Controller.Request;

import com.example.jobtest.Entity.User;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
@Schema(description = "Request body for create new User")
public class CreateUserReq extends User {
    @Schema(description = "User`s name")
    private String name;
    @Schema(description = "User`s email")
    private String email;

    public CreateUserReq(String name, String email, LocalDateTime registerDate) {
        this.name = name;
        this.email = email;
    }

    public CreateUserReq() {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
