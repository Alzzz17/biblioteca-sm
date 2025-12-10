package com.universidad.biblioteca.service;

import com.universidad.biblioteca.entity.Prestamo;
import com.universidad.biblioteca.entity.Usuario;
import com.universidad.biblioteca.entity.Libro;
import com.universidad.biblioteca.entity.EstadoPrestamo;
import com.universidad.biblioteca.repository.PrestamoRepository;
import com.universidad.biblioteca.service.LibroService;
import com.universidad.biblioteca.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private LibroService libroService;

    private static final int DIAS_PRESTAMO = 14;

    /**
     * Registra un nuevo préstamo (solo ADMIN)
     */
    public Prestamo registrarPrestamo(Long usuarioId, Long libroId) {
        Usuario usuario = usuarioService.obtenerUsuarioPorId(usuarioId);
        Libro libro = libroService.obtenerLibroPorId(libroId);

        // Validar que el usuario esté activo
        if (!usuario.getActivo()) {
            throw new RuntimeException("El usuario no está activo");
        }

        // Validar que el libro esté disponible
        if (!libro.getDisponible() || libro.getCantidadDisponible() <= 0) {
            throw new RuntimeException("El libro no está disponible");
        }

        // Validar que el usuario no tenga un préstamo activo del mismo libro
        if (prestamoRepository.tienePrestamosActivos(usuarioId, libroId)) {
            throw new RuntimeException("El usuario ya tiene un préstamo activo de este libro");
        }

        // Crear préstamo con fecha de devolución esperada en 14 días
        LocalDateTime fechaDevolucionEsperada = LocalDateTime.now().plusDays(DIAS_PRESTAMO);
        Prestamo prestamo = new Prestamo(usuario, libro, fechaDevolucionEsperada);

        // Guardar y reducir disponibilidad
        Prestamo prestamoGuardado = prestamoRepository.save(prestamo);
        libroService.reducirDisponibilidad(libroId);

        return prestamoGuardado;
    }

    /**
     * Registra la devolución de un préstamo (solo ADMIN)
     */
    public Prestamo registrarDevolucion(Long prestamoId) {
        Prestamo prestamo = obtenerPrestamoPorId(prestamoId);

        // Validar que el préstamo esté activo
        if (!prestamo.getEstado().equals(EstadoPrestamo.ACTIVO)) {
            throw new RuntimeException("El préstamo no está activo");
        }

        // Registrar fecha de devolución real
        prestamo.setFechaDevolucionReal(LocalDateTime.now());

        // Cambiar estado a DEVUELTO
        prestamo.setEstado(EstadoPrestamo.DEVUELTO);

        // Guardar y aumentar disponibilidad
        Prestamo prestamoActualizado = prestamoRepository.save(prestamo);
        libroService.aumentarDisponibilidad(prestamo.getLibro().getId());

        return prestamoActualizado;
    }

    /**
     * Obtiene un préstamo por ID
     */
    public Prestamo obtenerPrestamoPorId(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con ID: " + id));
    }

    /**
     * Obtiene todos los préstamos de un usuario
     */
    public List<Prestamo> obtenerPrestamosPorUsuario(Long usuarioId) {
        return prestamoRepository.findByUsuarioId(usuarioId);
    }

    /**
     * Obtiene todos los préstamos activos de un usuario
     */
    public List<Prestamo> obtenerPrestamosActivosPorUsuario(Long usuarioId) {
        return prestamoRepository.findPrestamosActivosByUsuario(usuarioId);
    }

    /**
     * Obtiene el historial completo de préstamos de un usuario
     */
    public List<Prestamo> obtenerHistorialPrestamosPorUsuario(Long usuarioId) {
        return prestamoRepository.findHistorialByUsuario(usuarioId);
    }

    /**
     * Obtiene todos los préstamos vencidos
     */
    public List<Prestamo> obtenerPrestamosvencidos() {
        return prestamoRepository.findPrestamosVencidos();
    }

    /**
     * Obtiene todos los préstamos
     */
    public List<Prestamo> obtenerTodosPrestamos() {
        return prestamoRepository.findAll();
    }

    /**
     * Verifica si un préstamo está vencido
     */
    public boolean estaVencido(Prestamo prestamo) {
        return prestamo.getEstado().equals(EstadoPrestamo.ACTIVO) &&
                LocalDateTime.now().isAfter(prestamo.getFechaDevolucionEsperada());
    }
}