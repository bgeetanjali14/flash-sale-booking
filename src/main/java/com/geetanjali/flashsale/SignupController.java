package com.geetanjali.flashsale;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class SignupController {

    public record Signup(
            @NotBlank @Pattern(regexp = "[a-z0-9]{3,20}") String username,
            @NotBlank @Size(min = 8, max = 50) String password) {}

    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public SignupController(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public void signup(@Valid @RequestBody Signup body) {
        try {
            users.save(new AppUser(body.username(), encoder.encode(body.password())));
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "User name already taken");
        }
    }
}
