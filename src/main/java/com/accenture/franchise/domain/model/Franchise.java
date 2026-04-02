package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Entidad de dominio que representa una Franquicia
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "franchises")
public class Franchise {
    
    @Id
    private String id;
    private String name;
    
    @Builder.Default
    private List<String> branchIds = new ArrayList<>();
    
    /**
     * Constructor de conveniencia
     */
    public Franchise(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.branchIds = new ArrayList<>();
    }
    
    /**
     * Método de negocio para agregar una sucursal
     */
    public void addBranch(String branchId) {
        if (branchId == null || branchId.isEmpty()) {
            throw new IllegalArgumentException("El ID de la sucursal no puede ser nulo o vacío");
        }
        this.branchIds.add(branchId);
    }
}
