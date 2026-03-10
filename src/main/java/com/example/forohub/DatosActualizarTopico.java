package com.example.forohub;

import jakarta.validation.constraints.NotBlank;

public record DatosActualizarTopico(

        @NotBlank
        String titulo,

        @NotBlank
        String mensaje

) {}
