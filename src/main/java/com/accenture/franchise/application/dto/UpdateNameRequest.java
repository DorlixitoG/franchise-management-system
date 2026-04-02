package com.accenture.franchise.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la actualización de nombre
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateNameRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String name;
}