package com.universidad.biblioteca.controller;

import com.universidad.biblioteca.dto.*;
import com.universidad.biblioteca.entity.Usuario;
import com.universidad.biblioteca.security.JwtTokenProvider;
import com.universidad.biblioteca.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;

    /**
     * POST: Registrar nuevo usuario
     * Endpoint público
     */
    @PostMapping("/register")
    public ResponseEntity<?> registrarUsuario(@Valid @RequestBody UsuarioRegistroDTO dto) {
        try {
            Usuario usuario = usuarioService.registrarUsuario(
                    dto.getEmail(),
                    dto.getContrasena(),
                    dto.getNombre(),
                    dto.getCedula()
            );

            UsuarioDTO usuarioDTO = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario registrado exitosamente", usuarioDTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * POST: Login de usuario
     * Endpoint público
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUsuario(@Valid @RequestBody LoginDTO dto) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getContrasena())
            );

            String token = tokenProvider.generateToken(authentication);
            Usuario usuario = usuarioService.obtenerUsuarioPorEmail(dto.getEmail());

            JwtAuthenticationResponseDTO response = new JwtAuthenticationResponseDTO(
                    token,
                    usuario.getId(),
                    usuario.getEmail(),
                    usuario.getNombre()
            );

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Email o contraseña incorrectos");
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}