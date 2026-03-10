package com.example.forohub;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @PostMapping
    public ResponseEntity login(@RequestBody DatosLogin datos) {

        var authToken = new UsernamePasswordAuthenticationToken(
                datos.email(),
                datos.password()
        );

        Authentication authentication =
                authenticationManager.authenticate(authToken);

        Usuario usuario = (Usuario) authentication.getPrincipal();

        String token = tokenService.generarToken(usuario);

        return ResponseEntity.ok(new DatosTokenJWT(token));
    }
}