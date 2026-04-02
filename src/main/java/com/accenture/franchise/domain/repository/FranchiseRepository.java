package com.accenture.franchise.domain.repository;

import com.accenture.franchise.domain.model.Franchise;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Interfaz de repositorio para la entidad Franchise
 * Define los contratos que deben cumplir las implementaciones en la capa de infraestructura
 */
public interface FranchiseRepository {
    
    /**
     * Guarda una franquicia
     */
    Mono<Franchise> save(Franchise franchise);
    
    /**
     * Busca una franquicia por ID
     */
    Mono<Franchise> findById(String id);
    
    /**
     * Busca todas las franquicias
     */
    Flux<Franchise> findAll();
    
    /**
     * Elimina una franquicia por ID
     */
    Mono<Void> deleteById(String id);
    
    /**
     * Verifica si existe una franquicia por ID
     */
    Mono<Boolean> existsById(String id);
}
