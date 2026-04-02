package com.accenture.franchise.infrastructure.persistence;

import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa la interfaz de dominio FranchiseRepository
 * usando el MongoFranchiseRepository de Spring Data
 */
@Component
@RequiredArgsConstructor
public class FranchiseRepositoryImpl implements FranchiseRepository {
    
    private final MongoFranchiseRepository mongoRepository;
    
    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return mongoRepository.save(franchise);
    }
    
    @Override
    public Mono<Franchise> findById(String id) {
        return mongoRepository.findById(id);
    }
    
    @Override
    public Flux<Franchise> findAll() {
        return mongoRepository.findAll();
    }
    
    @Override
    public Mono<Void> deleteById(String id) {
        return mongoRepository.deleteById(id);
    }
    
    @Override
    public Mono<Boolean> existsById(String id) {
        return mongoRepository.existsById(id);
    }
}
