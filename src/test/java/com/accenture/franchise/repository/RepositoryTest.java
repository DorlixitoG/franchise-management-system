package com.accenture.franchise.repository;

import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.infrastructure.persistence.MongoBranchRepository;
import com.accenture.franchise.infrastructure.persistence.MongoFranchiseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;
import reactor.test.StepVerifier;

/**
 * Tests de integración para repositorios
 */
@DataMongoTest
class RepositoryTest {

    @Autowired
    private MongoFranchiseRepository franchiseRepository;

    @Autowired
    private MongoBranchRepository branchRepository;

    @BeforeEach
    void setUp() {
        branchRepository.deleteAll().block();
        franchiseRepository.deleteAll().block();
    }

    @Test
    void saveFranchise_Success() {
        Franchise franchise = new Franchise("Test Franchise");

        StepVerifier.create(franchiseRepository.save(franchise))
                .expectNextMatches(saved -> saved.getId() != null && saved.getName().equals("Test Franchise"))
                .verifyComplete();
    }

    @Test
    void saveBranch_Success() {
        Branch branch = new Branch("Test Branch", "franchise-1");

        StepVerifier.create(branchRepository.save(branch))
                .expectNextMatches(saved -> saved.getId() != null && saved.getName().equals("Test Branch"))
                .verifyComplete();
    }

    @Test
    void findByFranchiseId_Success() {
        Branch branch1 = new Branch("Branch 1", "franchise-test");
        Branch branch2 = new Branch("Branch 2", "franchise-test");

        StepVerifier.create(
                        branchRepository.save(branch1)
                                .then(branchRepository.save(branch2))
                                .thenMany(branchRepository.findByFranchiseId("franchise-test"))
                )
                .expectNextCount(2)
                .verifyComplete();
    }
}