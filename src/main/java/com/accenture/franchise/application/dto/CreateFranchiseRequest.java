package com.accenture.franchise.application.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la creación de una franquicia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateFranchiseRequest {
    
    @NotBlank(message = "El nombre de la franquicia es obligatorio")
    private String name;
}
