package com.accenture.franchise.application.service;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio de aplicación para la gestión de franquicias
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FranchiseService {
    
    private final FranchiseRepository franchiseRepository;
    private final BranchRepository branchRepository;
    private final DtoMapper mapper;
    
    /**
     * Crea una nueva franquicia
     */
    public Mono<FranchiseResponse> createFranchise(CreateFranchiseRequest request) {
        log.info("Creando nueva franquicia: {}", request.getName());
        
        Franchise franchise = mapper.toFranchise(request);
        
        return franchiseRepository.save(franchise)
                .map(mapper::toFranchiseResponse)
                .doOnSuccess(response -> log.info("Franquicia creada exitosamente: {}", response.getId()));
    }
    
    /**
     * Agrega una sucursal a una franquicia existente
     */
    public Mono<BranchResponse> addBranchToFranchise(String franchiseId, CreateBranchRequest request) {
        log.info("Agregando sucursal {} a franquicia {}", request.getName(), franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia", franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = mapper.toBranch(request, franchiseId);
                    return branchRepository.save(branch)
                            .flatMap(savedBranch -> {
                                franchise.addBranch(savedBranch.getId());
                                return franchiseRepository.save(franchise)
                                        .thenReturn(savedBranch);
                            });
                })
                .map(mapper::toBranchResponse)
                .doOnSuccess(response -> log.info("Sucursal agregada exitosamente: {}", response.getId()));
    }
    
    /**
     * Obtiene el producto con más stock por sucursal para una franquicia
     */
    public Mono<TopStockProductResponse> getTopStockProductsByFranchise(String franchiseId) {
        log.info("Obteniendo productos con más stock para franquicia {}", franchiseId);
        
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia", franchiseId)))
                .flatMap(franchise -> 
                    branchRepository.findByFranchiseId(franchiseId)
                            .flatMap(branch -> {
                                return branch.getTopStockProduct()
                                        .map(product -> TopStockProductResponse.BranchTopProduct.builder()
                                                .branchId(branch.getId())
                                                .branchName(branch.getName())
                                                .topProduct(mapper.toProductResponse(product))
                                                .build())
                                        .map(Mono::just)
                                        .orElse(Mono.empty());
                            })
                            .collectList()
                            .map(branchTopProducts -> TopStockProductResponse.builder()
                                    .franchiseName(franchise.getName())
                                    .branches(branchTopProducts)
                                    .build())
                )
                .doOnSuccess(response -> log.info("Top stock products obtenidos para franquicia {}", franchiseId));
    }
    
    /**
     * Obtiene una franquicia por ID
     */
    public Mono<FranchiseResponse> getFranchiseById(String id) {
        log.info("Obteniendo franquicia con ID {}", id);
        
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia", id)))
                .map(mapper::toFranchiseResponse);
    }
    
    /**
     * Obtiene todas las franquicias
     */
    public Flux<FranchiseResponse> getAllFranchises() {
        log.info("Obteniendo todas las franquicias");
        
        return franchiseRepository.findAll()
                .map(mapper::toFranchiseResponse);
    }

    /**
     * Actualiza el nombre de una franquicia
     */
    public Mono<FranchiseResponse> updateFranchiseName(String franchiseId, UpdateNameRequest request) {
        log.info("Actualizando nombre de franquicia {} a {}", franchiseId, request.getName());

        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia", franchiseId)))
                .flatMap(franchise -> {
                    franchise.setName(request.getName());
                    return franchiseRepository.save(franchise);
                })
                .map(mapper::toFranchiseResponse)
                .doOnSuccess(response -> log.info("Nombre de franquicia actualizado: {}", response.getName()));
    }
}
