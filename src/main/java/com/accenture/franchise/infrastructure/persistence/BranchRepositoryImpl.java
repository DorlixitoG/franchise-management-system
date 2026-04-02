package com.accenture.franchise.infrastructure.persistence;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.repository.BranchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que implementa la interfaz de dominio BranchRepository
 * usando el MongoBranchRepository de Spring Data
 */
@Component
@RequiredArgsConstructor
public class BranchRepositoryImpl implements BranchRepository {
    
    private final MongoBranchRepository mongoRepository;
    
    @Override
    public Mono<Branch> save(Branch branch) {
        return mongoRepository.save(branch);
    }
    
    @Override
    public Mono<Branch> findById(String id) {
        return mongoRepository.findById(id);
    }
    
    @Override
    public Flux<Branch> findByFranchiseId(String franchiseId) {
        return mongoRepository.findByFranchiseId(franchiseId);
    }
    
    @Override
    public Flux<Branch> findAll() {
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
