package com.accenture.franchise.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO de respuesta para una sucursal
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchResponse {
    private String id;
    private String name;
    private String franchiseId;
    private List<ProductResponse> products;
}
