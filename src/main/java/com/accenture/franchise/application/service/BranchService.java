package com.accenture.franchise.application.service;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.domain.exception.InvalidOperationException;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación para la gestión de sucursales y productos
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BranchService {
    
    private final BranchRepository branchRepository;
    private final DtoMapper mapper;
    
    /**
     * Agrega un producto a una sucursal
     */
    public Mono<ProductResponse> addProductToBranch(String branchId, CreateProductRequest request) {
        log.info("Agregando producto {} a sucursal {}", request.getName(), branchId);
        
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", branchId)))
                .flatMap(branch -> {
                    Product product = mapper.toProduct(request);
                    branch.addProduct(product);
                    
                    return branchRepository.save(branch)
                            .map(savedBranch -> product);
                })
                .map(mapper::toProductResponse)
                .doOnSuccess(response -> log.info("Producto agregado exitosamente: {}", response.getId()));
    }
    
    /**
     * Elimina un producto de una sucursal
     */
    public Mono<Void> removeProductFromBranch(String branchId, String productId) {
        log.info("Eliminando producto {} de sucursal {}", productId, branchId);
        
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", branchId)))
                .flatMap(branch -> {
                    boolean removed = branch.removeProduct(productId);
                    
                    if (!removed) {
                        return Mono.error(new ResourceNotFoundException("Producto", productId));
                    }
                    
                    return branchRepository.save(branch)
                            .then();
                })
                .doOnSuccess(v -> log.info("Producto {} eliminado exitosamente", productId));
    }
    
    /**
     * Actualiza el stock de un producto en una sucursal
     */
    public Mono<ProductResponse> updateProductStock(String branchId, String productId, UpdateStockRequest request) {
        log.info("Actualizando stock del producto {} en sucursal {} a {}", productId, branchId, request.getStock());
        
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", branchId)))
                .flatMap(branch -> {
                    Product product = branch.findProductById(productId)
                            .orElseThrow(() -> new ResourceNotFoundException("Producto", productId));
                    
                    product.updateStock(request.getStock());
                    
                    return branchRepository.save(branch)
                            .map(savedBranch -> product);
                })
                .map(mapper::toProductResponse)
                .doOnSuccess(response -> log.info("Stock actualizado exitosamente para producto {}", productId));
    }
    
    /**
     * Obtiene una sucursal por ID
     */
    public Mono<BranchResponse> getBranchById(String id) {
        log.info("Obteniendo sucursal con ID {}", id);
        
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", id)))
                .map(mapper::toBranchResponse);
    }
    
    /**
     * Obtiene todas las sucursales
     */
    public Flux<BranchResponse> getAllBranches() {
        log.info("Obteniendo todas las sucursales");
        
        return branchRepository.findAll()
                .map(mapper::toBranchResponse);
    }
    
    /**
     * Obtiene todas las sucursales de una franquicia
     */
    public Flux<BranchResponse> getBranchesByFranchiseId(String franchiseId) {
        log.info("Obteniendo sucursales de franquicia {}", franchiseId);
        
        return branchRepository.findByFranchiseId(franchiseId)
                .map(mapper::toBranchResponse);
    }

    /**
     * Actualiza el nombre de una sucursal
     */
    public Mono<BranchResponse> updateBranchName(String branchId, UpdateNameRequest request) {
        log.info("Actualizando nombre de sucursal {} a {}", branchId, request.getName());

        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", branchId)))
                .flatMap(branch -> {
                    branch.setName(request.getName());
                    return branchRepository.save(branch);
                })
                .map(mapper::toBranchResponse)
                .doOnSuccess(response -> log.info("Nombre de sucursal actualizado: {}", response.getName()));
    }

    /**
     * Actualiza el nombre de un producto en una sucursal
     */
    public Mono<ProductResponse> updateProductName(String branchId, String productId, UpdateNameRequest request) {
        log.info("Actualizando nombre del producto {} en sucursal {} a {}", productId, branchId, request.getName());

        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal", branchId)))
                .flatMap(branch -> {
                    Product product = branch.findProductById(productId)
                            .orElseThrow(() -> new ResourceNotFoundException("Producto", productId));

                    product.setName(request.getName());

                    return branchRepository.save(branch)
                            .map(savedBranch -> product);
                })
                .map(mapper::toProductResponse)
                .doOnSuccess(response -> log.info("Nombre de producto actualizado: {}", response.getName()));
    }
}
