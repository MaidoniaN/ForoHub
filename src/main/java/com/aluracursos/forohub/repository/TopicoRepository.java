package com.aluracursos.forohub.repository;

import com.aluracursos.forohub.model.Topico;
import com.aluracursos.forohub.model.StatusTopico;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
    boolean existsByTituloAndMensaje(String titulo, String mensaje);
    boolean existsByTituloAndMensajeAndIdNot(String titulo, String mensaje, Long id);

    @Query("SELECT t FROM Topico t WHERE t.curso.nombre = :nombreCurso")
    List<Topico> findByCursoNombre(String nombreCurso);

    @Query("SELECT t FROM Topico t WHERE t.status = :status")
    List<Topico> findByStatus(StatusTopico status);

    // Nuevos métodos
    Page<Topico> findAll(Pageable pageable);


    @Query("SELECT t FROM Topico t WHERE t.curso.nombre LIKE %:nombreCurso% AND YEAR(t.fechaCreacion) = :anio")
    Page<Topico> findByCursoNombreAndYear(
            @Param("nombreCurso") String nombreCurso,
            @Param("anio") int anio,
            Pageable pageable);

    @Query("SELECT t FROM Topico t ORDER BY t.fechaCreacion ASC")
    List<Topico> findAllOrderByFechaCreacionAsc();

    @Query("SELECT t FROM Topico t WHERE YEAR(t.fechaCreacion) = :anio")
    Page<Topico> findByYear(@Param("anio") int anio, Pageable pageable);

    @Query("SELECT t FROM Topico t WHERE t.curso.nombre LIKE %:nombreCurso%")
    Page<Topico> findByCursoNombre(@Param("nombreCurso") String nombreCurso, Pageable pageable);

    @Query("SELECT t FROM Topico t WHERE " +
            "(:nombreCurso IS NULL OR t.curso.nombre LIKE %:nombreCurso%) AND " +
            "(:anio IS NULL OR YEAR(t.fechaCreacion) = :anio)")
    Page<Topico> buscarTopicos(
            @Param("nombreCurso") String nombreCurso,
            @Param("anio") Integer anio,
            Pageable pageable);


}