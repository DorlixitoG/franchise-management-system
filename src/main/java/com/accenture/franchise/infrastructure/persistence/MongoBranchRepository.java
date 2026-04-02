package com.accenture.franchise.infrastructure.persistence;

import com.accenture.franchise.domain.model.Branch;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

/**
 * Implementación MongoDB del repositorio de sucursales
 * Extiende ReactiveMongoRepository para obtener operaciones CRUD reactivas
 */
@Repository
public interface MongoBranchRepository extends ReactiveMongoRepository<Branch, String> {
    
    /**
     * Busca todas las sucursales de una franquicia específica
     */
    Flux<Branch> findByFranchiseId(String franchiseId);
}
