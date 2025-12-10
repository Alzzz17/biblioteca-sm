package com.universidad.biblioteca.controller;

import com.universidad.biblioteca.dto.*;
import com.universidad.biblioteca.entity.Libro;
import com.universidad.biblioteca.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*", maxAge = 3600)
public class LibroController {

    @Autowired
    private LibroService libroService;

    /**
     * POST: Crear nuevo libro
     * Requiere rol ADMIN
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> crearLibro(@Valid @RequestBody CrearLibroDTO dto) {
        try {
            Libro libro = libroService.crearLibro(
                    dto.getIsbn(),
                    dto.getTitulo(),
                    dto.getAutor(),
                    dto.getDescripcion(),
                    dto.getCantidadTotal()
            );

            LibroDTO libroDTO = new LibroDTO(libro);
            ApiResponseDTO response = new ApiResponseDTO(true, "Libro creado exitosamente", libroDTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * GET: Obtener todos los libros
     * Endpoint público
     */
    @GetMapping
    public ResponseEntity<?> obtenerTodosLibros() {
        try {
            List<Libro> libros = libroService.obtenerTodosLosLibros();
            List<LibroDTO> dtos = libros.stream()
                    .map(LibroDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Libros obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener libros");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener libros disponibles
     * Endpoint público
     */
    @GetMapping("/disponibles")
    public ResponseEntity<?> obtenerLibrosDisponibles() {
        try {
            List<Libro> libros = libroService.obtenerLibrosDisponibles();
            List<LibroDTO> dtos = libros.stream()
                    .map(LibroDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Libros disponibles obtenidos", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error al obtener libros");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Obtener libro por ID
     * Endpoint público
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerLibroPorId(@PathVariable Long id) {
        try {
            Libro libro = libroService.obtenerLibroPorId(id);
            LibroDTO dto = new LibroDTO(libro);
            ApiResponseDTO response = new ApiResponseDTO(true, "Libro obtenido", dto);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    /**
     * GET: Buscar libros por título
     * Endpoint público
     */
    @GetMapping("/buscar/titulo")
    public ResponseEntity<?> buscarPorTitulo(@RequestParam String titulo) {
        try {
            List<Libro> libros = libroService.buscarPorTitulo(titulo);
            List<LibroDTO> dtos = libros.stream()
                    .map(LibroDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Búsqueda completada", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error en la búsqueda");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * GET: Buscar libros por autor
     * Endpoint público
     */
    @GetMapping("/buscar/autor")
    public ResponseEntity<?> buscarPorAutor(@RequestParam String autor) {
        try {
            List<Libro> libros = libroService.buscarPorAutor(autor);
            List<LibroDTO> dtos = libros.stream()
                    .map(LibroDTO::new)
                    .collect(Collectors.toList());

            ApiResponseDTO response = new ApiResponseDTO(true, "Búsqueda completada", dtos);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (Exception e) {
            ApiResponseDTO response = new ApiResponseDTO(false, "Error en la búsqueda");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * PUT: Actualizar libro
     * Requiere rol ADMIN
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> actualizarLibro(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarLibroDTO dto) {
        try {
            Libro libro = libroService.actualizarLibro(
                    id,
                    dto.getTitulo(),
                    dto.getAutor(),
                    dto.getDescripcion(),
                    dto.getCantidadTotal()
            );

            LibroDTO libroDTO = new LibroDTO(libro);
            ApiResponseDTO response = new ApiResponseDTO(true, "Libro actualizado", libroDTO);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * DELETE: Eliminar libro
     * Requiere rol ADMIN
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> eliminarLibro(@PathVariable Long id) {
        try {
            libroService.eliminarLibro(id);
            ApiResponseDTO response = new ApiResponseDTO(true, "Libro eliminado exitosamente");
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (RuntimeException e) {
            ApiResponseDTO response = new ApiResponseDTO(false, e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}
