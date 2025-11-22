package com.example.jobtest.Controller;

import com.example.jobtest.Controller.Request.CreateUserReq;
import com.example.jobtest.Dto.UserDto;
import com.example.jobtest.Entity.User;
import com.example.jobtest.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping(path = "api/v1/Test/User")
@Tag(name = "User Management", description = "Operations related to users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
            summary = "Create new User",
            description = "Create new User"
    )
    @PostMapping(path = "/createUser")
    public void createUser(@Valid @RequestBody CreateUserReq user) {
        userService.createUser(user);
    }

    @Operation(
            summary = "Get all Users",
            description = "Get all Users"
    )
    @GetMapping(path = "/getAllUsers")
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsersDto());
    }

    @Operation(
            summary = "Get User by id",
            description = "Get User by id"
    )
    @GetMapping(path = "getUserById/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("userId") Long userId) {
        return ResponseEntity.ok(userService.getUserDtoById(userId));
    }

}
