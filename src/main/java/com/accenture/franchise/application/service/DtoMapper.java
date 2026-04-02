package com.accenture.franchise.application.service;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

/**
 * Componente para mapear entre entidades de dominio y DTOs
 */
@Component
public class DtoMapper {
    
    /**
     * Convierte una Franchise a FranchiseResponse
     */
    public FranchiseResponse toFranchiseResponse(Franchise franchise) {
        return FranchiseResponse.builder()
                .id(franchise.getId())
                .name(franchise.getName())
                .branchIds(franchise.getBranchIds())
                .build();
    }
    
    /**
     * Convierte una Branch a BranchResponse
     */
    public BranchResponse toBranchResponse(Branch branch) {
        return BranchResponse.builder()
                .id(branch.getId())
                .name(branch.getName())
                .franchiseId(branch.getFranchiseId())
                .products(branch.getProducts().stream()
                        .map(this::toProductResponse)
                        .collect(Collectors.toList()))
                .build();
    }
    
    /**
     * Convierte un Product a ProductResponse
     */
    public ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .stock(product.getStock())
                .build();
    }
    
    /**
     * Convierte un CreateFranchiseRequest a Franchise
     */
    public Franchise toFranchise(CreateFranchiseRequest request) {
        return new Franchise(request.getName());
    }
    
    /**
     * Convierte un CreateBranchRequest a Branch
     */
    public Branch toBranch(CreateBranchRequest request, String franchiseId) {
        return new Branch(request.getName(), franchiseId);
    }
    
    /**
     * Convierte un CreateProductRequest a Product
     */
    public Product toProduct(CreateProductRequest request) {
        return new Product(request.getName(), request.getStock());
    }
}
