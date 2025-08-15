package com.aluracursos.forohub.controller;

import com.aluracursos.forohub.dto.ActualizarTopicoRequest;
import com.aluracursos.forohub.dto.TopicoRequest;
import com.aluracursos.forohub.model.Topico;
import com.aluracursos.forohub.service.TopicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication; // <-- Importación necesaria
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @GetMapping
    public ResponseEntity<Page<Topico>> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(topicoService.listarTopicos(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Topico> obtenerTopicoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(topicoService.obtenerTopicoPorId(id));
    }

    @PostMapping
    public ResponseEntity<Topico> registrarTopico(
            @RequestBody @Valid TopicoRequest topicoRequest,
            UriComponentsBuilder uriComponentsBuilder) {
        Topico topicoRegistrado = topicoService.registrarTopico(topicoRequest);
        URI uri = uriComponentsBuilder.path("/topicos/{id}")
                .buildAndExpand(topicoRegistrado.getId())
                .toUri();
        return ResponseEntity.created(uri).body(topicoRegistrado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(
            @PathVariable Long id,
            Authentication authentication) { // <-- Se inyecta Authentication
        topicoService.eliminarTopico(id, authentication); // <-- Se pasa a la capa de servicio
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<Page<Topico>> buscarTopicos(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 5) Pageable pageable) {
        return ResponseEntity.ok(topicoService.buscarTopicos(curso, anio, pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Topico> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid ActualizarTopicoRequest request,
            Authentication authentication) { // <-- Se inyecta Authentication
        return ResponseEntity.ok(topicoService.actualizarTopico(id, request, authentication)); // <-- Se pasa a la capa de servicio
    }
}
