package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

/**
 * Entidad de dominio que representa un Producto
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    
    private String id;
    private String name;
    private Integer stock;
    
    /**
     * Constructor de conveniencia para crear un producto con ID generado automáticamente
     */
    public Product(String name, Integer stock) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.stock = stock;
    }
    
    /**
     * Método de negocio para actualizar el stock
     */
    public void updateStock(Integer newStock) {
        if (newStock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        this.stock = newStock;
    }
}
