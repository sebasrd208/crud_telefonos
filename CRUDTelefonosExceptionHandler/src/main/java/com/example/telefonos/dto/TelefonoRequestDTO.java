package com.example.telefonos.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
public class TelefonoRequestDTO {

    @NotBlank(message = "La marca es un campo obligatorio.")
    private String marca;

    @NotBlank(message = "La categoria es un campo obligatorio.")
    private String categoria;

    @NotNull(message = "El precio es un campo obligatorio.")
    @Min(value = 0, message = "El precio no puede ser negativo")
    private double precio;
}
