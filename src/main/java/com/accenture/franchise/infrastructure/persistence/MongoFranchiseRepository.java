package com.accenture.franchise.infrastructure.persistence;

import com.accenture.franchise.domain.model.Franchise;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

/**
 * Implementación MongoDB del repositorio de franquicias
 * Extiende ReactiveMongoRepository para obtener operaciones CRUD reactivas
 */
@Repository
public interface MongoFranchiseRepository extends ReactiveMongoRepository<Franchise, String> {
}
