package com.presgo.backend.controller;

import jakarta.validation.constraints.NotBlank;

public record ObraRequest(
        @NotBlank String nombre,
        String cliente,
        String direccion,
        String ciudad
) {
}
