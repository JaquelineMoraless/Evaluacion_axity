
package com.rentavehiculos.backend.controller;

import com.rentavehiculos.backend.dto.LoginRequest;
import com.rentavehiculos.backend.dto.AuthResponse;
import com.rentavehiculos.backend.security.JwtService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // Endpoint para iniciar sesión
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        // Valida las credenciales del empleado
        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()
                        )
                );

        // Obtiene los datos del empleado autenticado
        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        // Genera el token JWT
        String token = jwtService.generateToken(userDetails);

        // Obtiene el rol del empleado
        String role = userDetails.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .findFirst()
                .orElse("ROLE_EMPLOYEE")
                .replace("ROLE_", "");

        // Devuelve la respuesta
        AuthResponse response = new AuthResponse(
                token,
                userDetails.getUsername(),
                role
        );

        return ResponseEntity.ok(response);
    }
}
