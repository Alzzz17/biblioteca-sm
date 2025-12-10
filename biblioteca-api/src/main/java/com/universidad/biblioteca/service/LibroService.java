package com.universidad.biblioteca.service;

import com.universidad.biblioteca.entity.Libro;
import com.universidad.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    /**
     * Crea un nuevo libro (solo ADMIN)
     */
    public Libro crearLibro(String isbn, String titulo, String autor, String descripcion, Integer cantidadTotal) {
        // Validar que el ISBN no exista
        if (libroRepository.existsByIsbn(isbn)) {
            throw new RuntimeException("El ISBN ya está registrado");
        }

        if (cantidadTotal <= 0) {
            throw new RuntimeException("La cantidad total debe ser mayor a 0");
        }

        Libro libro = new Libro(isbn, titulo, autor, descripcion, cantidadTotal);
        return libroRepository.save(libro);
    }

    /**
     * Obtiene un libro por ID
     */
    public Libro obtenerLibroPorId(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ID: " + id));
    }

    /**
     * Obtiene un libro por ISBN
     */
    public Libro obtenerLibroPorIsbn(String isbn) {
        return libroRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con ISBN: " + isbn));
    }

    /**
     * Obtiene todos los libros
     */
    public List<Libro> obtenerTodosLosLibros() {
        return libroRepository.findAll();
    }

    /**
     * Obtiene libros disponibles
     */
    public List<Libro> obtenerLibrosDisponibles() {
        return libroRepository.findAllDisponibles();
    }

    /**
     * Busca libros por título
     */
    public List<Libro> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo);
    }

    /**
     * Busca libros por título y que estén disponibles
     */
    public List<Libro> buscarPorTituloDisponible(String titulo) {
        return libroRepository.findByTituloAndDisponible(titulo);
    }

    /**
     * Busca libros por autor
     */
    public List<Libro> buscarPorAutor(String autor) {
        return libroRepository.findByAutorContainingIgnoreCase(autor);
    }

    /**
     * Actualiza un libro (solo ADMIN)
     */
    public Libro actualizarLibro(Long id, String titulo, String autor, String descripcion, Integer cantidadTotal) {
        Libro libro = obtenerLibroPorId(id);

        if (cantidadTotal <= 0) {
            throw new RuntimeException("La cantidad total debe ser mayor a 0");
        }

        // Calcular diferencia en cantidad
        int diferencia = cantidadTotal - libro.getCantidadTotal();
        libro.setCantidadDisponible(libro.getCantidadDisponible() + diferencia);

        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setDescripcion(descripcion);
        libro.setCantidadTotal(cantidadTotal);

        // Actualizar disponibilidad
        libro.setDisponible(libro.getCantidadDisponible() > 0);

        return libroRepository.save(libro);
    }

    /**
     * Elimina un libro (solo ADMIN)
     */
    public void eliminarLibro(Long id) {
        Libro libro = obtenerLibroPorId(id);
        libroRepository.delete(libro);
    }

    /**
     * Reduce la cantidad disponible al prestar
     */
    public void reducirDisponibilidad(Long libroId) {
        Libro libro = obtenerLibroPorId(libroId);
        libro.setCantidadDisponible(libro.getCantidadDisponible() - 1);
        libro.setDisponible(libro.getCantidadDisponible() > 0);
        libroRepository.save(libro);
    }

    /**
     * Aumenta la cantidad disponible al devolver
     */
    public void aumentarDisponibilidad(Long libroId) {
        Libro libro = obtenerLibroPorId(libroId);
        libro.setCantidadDisponible(libro.getCantidadDisponible() + 1);
        libro.setDisponible(libro.getCantidadDisponible() > 0);
        libroRepository.save(libro);
    }
}