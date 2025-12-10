package com.universidad.biblioteca.controller;

import com.universidad.biblioteca.dto.ApiResponseDTO;
import com.universidad.biblioteca.dto.UsuarioDTO;
import com.universidad.biblioteca.entity.Usuario;
import com.universidad.biblioteca.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*", maxAge = 3600)
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * GET: Obtener datos del usuario por ID
     * Requiere autenticación
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> obtenerUsuario(@PathVariable Long id) {
        try {
            Usuario usuario = usuarioService.obtenerUsuarioPorId(id);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario obtenido", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET: Obtener usuario por email
     * Requiere autenticación ADMIN
     */
    @GetMapping("/email/{email}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> obtenerUsuarioPorEmail(@PathVariable String email) {
        try {
            Usuario usuario = usuarioService.obtenerUsuarioPorEmail(email);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario obtenido", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET: Obtener usuario por cédula
     * Requiere autenticación ADMIN
     */
    @GetMapping("/cedula/{cedula}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> obtenerUsuarioPorCedula(@PathVariable String cedula) {
        try {
            Usuario usuario = usuarioService.obtenerUsuarioPorCedula(cedula);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario obtenido", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * PUT: Actualizar datos del usuario
     * Requiere autenticación
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Long id,
            @RequestParam String nombre,
            @RequestParam String cedula) {
        try {
            Usuario usuario = usuarioService.actualizarUsuario(id, nombre, cedula);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario actualizado", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * DELETE: Desactivar usuario
     * Requiere autenticación ADMIN
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> desactivarUsuario(@PathVariable Long id) {
        try {
            Usuario usuario = usuarioService.desactivarUsuario(id);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario desactivado", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * POST: Activar usuario
     * Requiere autenticación ADMIN
     */
    @PostMapping("/{id}/activar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> activarUsuario(@PathVariable Long id) {
        try {
            Usuario usuario = usuarioService.activarUsuario(id);
            UsuarioDTO dto = new UsuarioDTO(usuario);
            ApiResponseDTO response = new ApiResponseDTO(true, "Usuario activado", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}
