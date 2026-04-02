package com.accenture.franchise.infrastructure.web;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.BranchService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controller REST para la gestión de sucursales y productos
 */
@RestController
@RequestMapping("/branches")
@RequiredArgsConstructor
public class BranchController {
    
    private final BranchService branchService;
    
    /**
     * Endpoint 3: Agregar un producto a una sucursal
     * POST /branches/{id}/products
     */
    @PostMapping("/{branchId}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProductResponse> addProductToBranch(
            @PathVariable String branchId,
            @Valid @RequestBody CreateProductRequest request) {
        return branchService.addProductToBranch(branchId, request);
    }
    
    /**
     * Endpoint 4: Eliminar un producto de una sucursal
     * DELETE /branches/{id}/products/{productId}
     */
    @DeleteMapping("/{branchId}/products/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> removeProductFromBranch(
            @PathVariable String branchId,
            @PathVariable String productId) {
        return branchService.removeProductFromBranch(branchId, productId);
    }
    
    /**
     * Endpoint 5: Modificar el stock de un producto
     * PATCH /branches/{id}/products/{productId}/stock
     */
    @PatchMapping("/{branchId}/products/{productId}/stock")
    public Mono<ProductResponse> updateProductStock(
            @PathVariable String branchId,
            @PathVariable String productId,
            @Valid @RequestBody UpdateStockRequest request) {
        return branchService.updateProductStock(branchId, productId, request);
    }
    
    /**
     * Obtener una sucursal por ID
     */
    @GetMapping("/{id}")
    public Mono<BranchResponse> getBranchById(@PathVariable String id) {
        return branchService.getBranchById(id);
    }
    
    /**
     * Obtener todas las sucursales
     */
    @GetMapping
    public Flux<BranchResponse> getAllBranches() {
        return branchService.getAllBranches();
    }

    /**
     * Actualizar el nombre de una sucursal
     */
    @PatchMapping("/{branchId}/name")
    public Mono<BranchResponse> updateBranchName(
            @PathVariable String branchId,
            @Valid @RequestBody UpdateNameRequest request) {
        return branchService.updateBranchName(branchId, request);
    }

    /**
     * Actualizar el nombre de un producto
     */
    @PatchMapping("/{branchId}/products/{productId}/name")
    public Mono<ProductResponse> updateProductName(
            @PathVariable String branchId,
            @PathVariable String productId,
            @Valid @RequestBody UpdateNameRequest request) {
        return branchService.updateProductName(branchId, productId, request);
    }
}
