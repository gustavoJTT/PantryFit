package br.com.pantryfit.controller;

import br.com.pantryfit.dto.UserRequest;
import br.com.pantryfit.dto.UserResponse;
import br.com.pantryfit.service.UserService;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/users/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody UserRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.register(request));
    }

    @PostMapping("/auth/login")
    public UserResponse login(Principal principal) {
        return userService.getCurrentUser(principal.getName());
    }

    @GetMapping("/users/me")
    public UserResponse currentUser(Principal principal) {
        return userService.getCurrentUser(principal.getName());
    }
}
