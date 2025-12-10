package com.universidad.biblioteca.repository;

import com.universidad.biblioteca.entity.Prestamo;
import com.universidad.biblioteca.entity.EstadoPrestamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {

    // Obtener todos los préstamos de un usuario
    List<Prestamo> findByUsuarioId(Long usuarioId);

    // Obtener préstamos activos de un usuario
    List<Prestamo> findByUsuarioIdAndEstado(Long usuarioId, EstadoPrestamo estado);

    // Obtener préstamos activos de un libro
    List<Prestamo> findByLibroIdAndEstado(Long libroId, EstadoPrestamo estado);

    // Obtener préstamos vencidos
    @Query("SELECT p FROM Prestamo p WHERE p.estado = 'ACTIVO' AND p.fechaDevolucionEsperada < CURRENT_TIMESTAMP")
    List<Prestamo> findPrestamosVencidos();

    // Obtener préstamos activos de un usuario
    @Query("SELECT p FROM Prestamo p WHERE p.usuario.id = :usuarioId AND p.estado = 'ACTIVO'")
    List<Prestamo> findPrestamosActivosByUsuario(@Param("usuarioId") Long usuarioId);

    // Obtener historial de préstamos de un usuario (activos y devueltos)
    @Query("SELECT p FROM Prestamo p WHERE p.usuario.id = :usuarioId ORDER BY p.fechaPrestamo DESC")
    List<Prestamo> findHistorialByUsuario(@Param("usuarioId") Long usuarioId);

    // Verificar si un usuario tiene un préstamo activo de un libro
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Prestamo p " +
            "WHERE p.usuario.id = :usuarioId AND p.libro.id = :libroId AND p.estado = 'ACTIVO'")
    boolean tienePrestamosActivos(@Param("usuarioId") Long usuarioId, @Param("libroId") Long libroId);

    // Obtener préstamo por ID (con verificación)
    Optional<Prestamo> findById(Long id);

    // Contar préstamos activos en un rango de fechas
    @Query("SELECT COUNT(p) FROM Prestamo p WHERE p.estado = 'ACTIVO' " +
            "AND p.fechaPrestamo BETWEEN :fechaInicio AND :fechaFin")
    Long countPrestamosActivosPorFecha(@Param("fechaInicio") LocalDateTime fechaInicio,
                                       @Param("fechaFin") LocalDateTime fechaFin);
}