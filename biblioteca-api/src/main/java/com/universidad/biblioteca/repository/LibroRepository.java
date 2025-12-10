package com.universidad.biblioteca.repository;

import com.universidad.biblioteca.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    // Buscar libro por ISBN
    Optional<Libro> findByIsbn(String isbn);

    // Buscar libros por título (búsqueda parcial)
    List<Libro> findByTituloContainingIgnoreCase(String titulo);

    // Buscar libros por autor (búsqueda parcial)
    List<Libro> findByAutorContainingIgnoreCase(String autor);

    // Buscar libros disponibles
    @Query("SELECT l FROM Libro l WHERE l.disponible = true AND l.cantidadDisponible > 0")
    List<Libro> findAllDisponibles();

    // Buscar libros por título y disponibilidad
    @Query("SELECT l FROM Libro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%')) " +
            "AND l.disponible = true AND l.cantidadDisponible > 0")
    List<Libro> findByTituloAndDisponible(@Param("titulo") String titulo);

    // Verificar si existe un ISBN
    boolean existsByIsbn(String isbn);
}
