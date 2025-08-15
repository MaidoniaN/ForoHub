package com.aluracursos.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record ActualizarTopicoRequest(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotBlank String status
) {}