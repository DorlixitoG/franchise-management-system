package com.accenture.franchise.domain.repository;

import com.accenture.franchise.domain.model.Branch;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Interfaz de repositorio para la entidad Branch
 * Define los contratos que deben cumplir las implementaciones en la capa de infraestructura
 */
public interface BranchRepository {
    
    /**
     * Guarda una sucursal
     */
    Mono<Branch> save(Branch branch);
    
    /**
     * Busca una sucursal por ID
     */
    Mono<Branch> findById(String id);
    
    /**
     * Busca todas las sucursales de una franquicia
     */
    Flux<Branch> findByFranchiseId(String franchiseId);
    
    /**
     * Busca todas las sucursales
     */
    Flux<Branch> findAll();
    
    /**
     * Elimina una sucursal por ID
     */
    Mono<Void> deleteById(String id);
    
    /**
     * Verifica si existe una sucursal por ID
     */
    Mono<Boolean> existsById(String id);
}
