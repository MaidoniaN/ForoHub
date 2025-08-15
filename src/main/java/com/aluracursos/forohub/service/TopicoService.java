package com.aluracursos.forohub.service;

import com.aluracursos.forohub.dto.ActualizarTopicoRequest;
import com.aluracursos.forohub.model.*;
import com.aluracursos.forohub.repository.*;
import com.aluracursos.forohub.dto.TopicoRequest;
import com.aluracursos.forohub.exceptions.DuplicateTopicException;
import com.aluracursos.forohub.exceptions.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import org.springframework.security.core.userdetails.UserDetails;


import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    @Transactional
    public Topico registrarTopico(TopicoRequest topicoRequest) {
        // Verificar si ya existe un tópico con el mismo título y mensaje
        if (topicoRepository.existsByTituloAndMensaje(topicoRequest.titulo(), topicoRequest.mensaje())) {
            throw new DuplicateTopicException("Ya existe un tópico con el mismo título y mensaje");
        }

        // Obtener el autor y el curso
        Usuario autor = usuarioRepository.findById(topicoRequest.autorId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        Curso curso = cursoRepository.findById(topicoRequest.cursoId())
                .orElseThrow(() -> new ResourceNotFoundException("Curso no encontrado"));

        // Crear y guardar el nuevo tópico
        Topico topico = new Topico();
        topico.setTitulo(topicoRequest.titulo());
        topico.setMensaje(topicoRequest.mensaje());
        topico.setFechaCreacion(LocalDateTime.now());
        topico.setStatus(StatusTopico.ABIERTO);
        topico.setAutor(autor);
        topico.setCurso(curso);

        return topicoRepository.save(topico);
    }

    public List<Topico> listarTopicos() {
        return topicoRepository.findAll();
    }

    public Topico obtenerTopicoPorId(Long id) {
        return topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));
    }

    public List<Topico> listarTopicosPorCurso(String nombreCurso) {
        return topicoRepository.findByCursoNombre(nombreCurso);
    }

    public List<Topico> listarTopicosPorStatus(StatusTopico status) {
        return topicoRepository.findByStatus(status);
    }

    @Transactional
    public void eliminarTopico(Long id, Authentication authentication) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));

        // Obtener el usuario autenticado
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Usuario usuarioAutenticado = usuarioRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario autenticado no encontrado"));

        // Validar que el usuario sea el autor del tópico
        if (!topico.getAutor().equals(usuarioAutenticado)) {
            throw new SecurityException("No tienes permiso para eliminar este tópico");
        }

        topicoRepository.deleteById(id);
    }

    // Nuevos métodos
    public Page<Topico> listarTopicos(Pageable pageable) {
        return topicoRepository.findAll(pageable);
    }

    public Page<Topico> listarTopicosPorCursoYYear(String nombreCurso, int anio, Pageable pageable) {
        return topicoRepository.findByCursoNombreAndYear(nombreCurso, anio, pageable);
    }

    public List<Topico> listarTopicosRecientes() {
        return topicoRepository.findAllOrderByFechaCreacionAsc();
    }

    public Page<Topico> buscarTopicos(String nombreCurso, Integer anio, Pageable pageable) {
        return topicoRepository.buscarTopicos(nombreCurso, anio, pageable);
    }

    // actualizar topico
    @Transactional
    public Topico actualizarTopico(Long id, ActualizarTopicoRequest request, Authentication authentication) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tópico no encontrado"));

        // Obtener el usuario autenticado
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Usuario usuarioAutenticado = usuarioRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario autenticado no encontrado"));

        // Validar que el usuario sea el autor del tópico
        if (!topico.getAutor().equals(usuarioAutenticado)) {
            throw new SecurityException("No tienes permiso para actualizar este tópico");
        }

        // Verifica duplicados (excepto con él mismo)
        if (topicoRepository.existsByTituloAndMensajeAndIdNot(
                request.titulo(),
                request.mensaje(),
                id)) {
            throw new DuplicateTopicException("Ya existe otro tópico con el mismo título y mensaje");
        }

        topico.setTitulo(request.titulo());
        topico.setMensaje(request.mensaje());
        topico.setStatus(StatusTopico.valueOf(request.status()));

        return topicoRepository.save(topico);
    }
}
