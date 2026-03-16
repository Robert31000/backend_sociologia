package com.example.egresados_uagrm.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.DTO.AdminCreateUserRequest;
import com.example.DTO.AuthResponse;
import com.example.DTO.ChangePasswordRequest;
import com.example.DTO.EgresadoRegisterRequest;
import com.example.DTO.LoginRequest;
import com.example.DTO.RegisterRequest;
import com.example.egresados_uagrm.entity.User;
import com.example.egresados_uagrm.security.JwtService;
import com.example.egresados_uagrm.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(UserService userService,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register-egresado")
    public ResponseEntity<?> registerEgresado(@Valid @RequestBody EgresadoRegisterRequest request) {
        User user = userService.registerEgresado(request);
        return ResponseEntity.ok("Egresado registrado correctamente con registro: " + user.getRegistro());
    }

    // Registro público
    @PostMapping("/register-empleador")
    public ResponseEntity<?> registerEmpleador(@Valid @RequestBody RegisterRequest request) {
        User user = userService.registerEmpleador(request);
        return ResponseEntity.ok("Empleador registrado correctamente con registro: " + user.getRegistro());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.registro(), // username = registro
                            request.password()));

            User user = (User) authentication.getPrincipal();
            userService.updateLastLogin(user);

            String token = jwtService.generateToken(user);

            List<String> roles = user.getRoles().stream()
                    .map(role -> role.getName().name())
                    .toList();

            AuthResponse response = new AuthResponse(
                    token,
                    user.getRegistro(),
                    user.getEmail(),
                    roles);

            return ResponseEntity.ok(response);
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Registro o contraseña incorrectos");
        }
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordRequest request) {
        userService.changePassword(request);
        return ResponseEntity.ok("Contraseña actualizada correctamente");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/users")
    public ResponseEntity<User> createUser(@RequestBody AdminCreateUserRequest request) {
        User user = userService.registerWithRoles(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

}
