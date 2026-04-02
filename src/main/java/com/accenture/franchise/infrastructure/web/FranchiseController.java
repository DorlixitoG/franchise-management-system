package com.accenture.franchise.infrastructure.web;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.FranchiseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controller REST para la gestión de franquicias
 */
@RestController
@RequestMapping("/franchises")
@RequiredArgsConstructor
public class FranchiseController {
    
    private final FranchiseService franchiseService;
    
    /**
     * Endpoint 1: Crear una nueva franquicia
     * POST /franchises
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<FranchiseResponse> createFranchise(@Valid @RequestBody CreateFranchiseRequest request) {
        return franchiseService.createFranchise(request);
    }
    
    /**
     * Endpoint 2: Agregar una sucursal a una franquicia
     * POST /franchises/{id}/branches
     */
    @PostMapping("/{franchiseId}/branches")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<BranchResponse> addBranchToFranchise(
            @PathVariable String franchiseId,
            @Valid @RequestBody CreateBranchRequest request) {
        return franchiseService.addBranchToFranchise(franchiseId, request);
    }
    
    /**
     * Endpoint 6: Obtener el producto con más stock por sucursal para una franquicia
     * GET /franchises/{id}/top-stock-products
     */
    @GetMapping("/{franchiseId}/top-stock-products")
    public Mono<TopStockProductResponse> getTopStockProducts(@PathVariable String franchiseId) {
        return franchiseService.getTopStockProductsByFranchise(franchiseId);
    }
    
    /**
     * Obtener una franquicia por ID
     */
    @GetMapping("/{id}")
    public Mono<FranchiseResponse> getFranchiseById(@PathVariable String id) {
        return franchiseService.getFranchiseById(id);
    }
    
    /**
     * Obtener todas las franquicias
     */
    @GetMapping
    public Flux<FranchiseResponse> getAllFranchises() {
        return franchiseService.getAllFranchises();
    }

    /**
     *Actualizar el nombre de una franquicia
     */
    @PatchMapping("/{franchiseId}/name")
    public Mono<FranchiseResponse> updateFranchiseName(
            @PathVariable String franchiseId,
            @Valid @RequestBody UpdateNameRequest request) {
        return franchiseService.updateFranchiseName(franchiseId, request);
    }
}
