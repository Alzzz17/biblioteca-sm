package com.universidad.biblioteca.controller;

import com.universidad.biblioteca.dto.*;
import com.universidad.biblioteca.entity.Prestamo;
import com.universidad.biblioteca.service.PrestamoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/prestamos")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    /**
     * POST: Registrar nuevo préstamo
     * Requiere rol ADMIN
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> registrarPrestamo(@Valid @RequestBody CrearPrestamoDTO dto) {
        try {
            Prestamo prestamo = prestamoService.registrarPrestamo(dto.getUsuarioId(), dto.getLibroId());
            PrestamoDTO prestamoDTO = new PrestamoDTO(prestamo);
            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamo registrado exitosamente", prestamoDTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET: Obtener préstamo por ID
     * Requiere autenticación
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> obtenerPrestamo(@PathVariable Long id) {
        try {
            Prestamo prestamo = prestamoService.obtenerPrestamoPorId(id);
            PrestamoDTO dto = new PrestamoDTO(prestamo);
            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamo obtenido", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET: Obtener todos los préstamos de un usuario
     * Requiere autenticación
     */
    @GetMapping("/usuario/{usuarioId}")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> obtenerPrestamosPorUsuario(@PathVariable Long usuarioId) {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerPrestamosPorUsuario(usuarioId);
            List<PrestamoDTO> dtos = prestamos.stream()
                    .map(PrestamoDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamos obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener préstamos");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener préstamos activos de un usuario
     * Requiere autenticación
     */
    @GetMapping("/usuario/{usuarioId}/activos")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> obtenerPrestamosActivos(@PathVariable Long usuarioId) {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerPrestamosActivosPorUsuario(usuarioId);
            List<PrestamoDTO> dtos = prestamos.stream()
                    .map(PrestamoDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamos activos obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener préstamos");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener historial de préstamos de un usuario
     * Requiere autenticación
     */
    @GetMapping("/usuario/{usuarioId}/historial")
    @PreAuthorize("hasRole('USUARIO') or hasRole('ADMIN')")
    public ResponseEntity<?> obtenerHistorialPrestamos(@PathVariable Long usuarioId) {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerHistorialPrestamosPorUsuario(usuarioId);
            List<PrestamoDTO> dtos = prestamos.stream()
                    .map(PrestamoDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Historial de préstamos obtenido", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener historial");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener todos los préstamos
     * Requiere rol ADMIN
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> obtenerTodosPrestamos() {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerTodosPrestamos();
            List<PrestamoDTO> dtos = prestamos.stream()
                    .map(PrestamoDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamos obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener préstamos");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener préstamos vencidos
     * Requiere rol ADMIN
     */
    @GetMapping("/vencidos")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> obtenerPrestamosVencidos() {
        try {
            List<Prestamo> prestamos = prestamoService.obtenerPrestamosvencidos();
            List<PrestamoDTO> dtos = prestamos.stream()
                    .map(PrestamoDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Préstamos vencidos obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener préstamos vencidos");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * PUT: Registrar devolución de préstamo
     * Requiere rol ADMIN
     */
    @PutMapping("/devolver/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> registrarDevolucion(@PathVariable Long id) {
        try {
            Prestamo prestamo = prestamoService.registrarDevolucion(id);
            PrestamoDTO dto = new PrestamoDTO(prestamo);
            ApiResponseDTO response = new ApiResponseDTO(true, "Devolución registrada", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
}