package com.accenture.franchise.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Entidad de dominio que representa una Sucursal
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "branches")
public class Branch {
    
    private String id;
    private String name;
    private String franchiseId;
    
    @Builder.Default
    private List<Product> products = new ArrayList<>();
    
    /**
     * Constructor de conveniencia
     */
    public Branch(String name, String franchiseId) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.franchiseId = franchiseId;
        this.products = new ArrayList<>();
    }
    
    /**
     * Método de negocio para agregar un producto
     */
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        this.products.add(product);
    }
    
    /**
     * Método de negocio para eliminar un producto por ID
     */
    public boolean removeProduct(String productId) {
        return this.products.removeIf(p -> p.getId().equals(productId));
    }
    
    /**
     * Método de negocio para buscar un producto por ID
     */
    public Optional<Product> findProductById(String productId) {
        return this.products.stream()
                .filter(p -> p.getId().equals(productId))
                .findFirst();
    }
    
    /**
     * Método de negocio para obtener el producto con más stock
     */
    public Optional<Product> getTopStockProduct() {
        return this.products.stream()
                .max((p1, p2) -> Integer.compare(p1.getStock(), p2.getStock()));
    }
}
