package com.accenture.franchise.service;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.DtoMapper;
import com.accenture.franchise.application.service.FranchiseService;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Franchise;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import com.accenture.franchise.domain.repository.FranchiseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para FranchiseService
 */
@ExtendWith(MockitoExtension.class)
class FranchiseServiceTest {
    
    @Mock
    private FranchiseRepository franchiseRepository;
    
    @Mock
    private BranchRepository branchRepository;
    
    @Mock
    private DtoMapper mapper;
    
    @InjectMocks
    private FranchiseService franchiseService;
    
    private Franchise franchise;
    private Branch branch;
    private CreateFranchiseRequest createFranchiseRequest;
    private CreateBranchRequest createBranchRequest;
    private FranchiseResponse franchiseResponse;
    private BranchResponse branchResponse;
    
    @BeforeEach
    void setUp() {
        franchise = new Franchise("McDonald's");
        franchise.setId("franchise-1");
        
        branch = new Branch("Sucursal Centro", "franchise-1");
        branch.setId("branch-1");
        
        createFranchiseRequest = CreateFranchiseRequest.builder()
                .name("McDonald's")
                .build();
        
        createBranchRequest = CreateBranchRequest.builder()
                .name("Sucursal Centro")
                .build();
        
        franchiseResponse = FranchiseResponse.builder()
                .id("franchise-1")
                .name("McDonald's")
                .branchIds(new ArrayList<>())
                .build();
        
        branchResponse = BranchResponse.builder()
                .id("branch-1")
                .name("Sucursal Centro")
                .franchiseId("franchise-1")
                .products(new ArrayList<>())
                .build();
    }
    
    @Test
    void createFranchise_Success() {
        when(mapper.toFranchise(createFranchiseRequest)).thenReturn(franchise);
        when(franchiseRepository.save(any(Franchise.class))).thenReturn(Mono.just(franchise));
        when(mapper.toFranchiseResponse(franchise)).thenReturn(franchiseResponse);
        
        Mono<FranchiseResponse> result = franchiseService.createFranchise(createFranchiseRequest);
        
        StepVerifier.create(result)
                .expectNext(franchiseResponse)
                .verifyComplete();
        
        verify(franchiseRepository, times(1)).save(any(Franchise.class));
    }
    
    @Test
    void addBranchToFranchise_Success() {
        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.just(franchise));
        when(mapper.toBranch(createBranchRequest, "franchise-1")).thenReturn(branch);
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        when(franchiseRepository.save(any(Franchise.class))).thenReturn(Mono.just(franchise));
        when(mapper.toBranchResponse(branch)).thenReturn(branchResponse);
        
        Mono<BranchResponse> result = franchiseService.addBranchToFranchise("franchise-1", createBranchRequest);
        
        StepVerifier.create(result)
                .expectNext(branchResponse)
                .verifyComplete();
        
        verify(franchiseRepository, times(1)).findById("franchise-1");
        verify(branchRepository, times(1)).save(any(Branch.class));
    }
    
    @Test
    void addBranchToFranchise_FranchiseNotFound() {
        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.empty());
        
        Mono<BranchResponse> result = franchiseService.addBranchToFranchise("franchise-1", createBranchRequest);
        
        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
    
    @Test
    void getTopStockProductsByFranchise_Success() {
        Product product1 = new Product("Producto 1", 100);
        Product product2 = new Product("Producto 2", 50);
        
        branch.addProduct(product1);
        branch.addProduct(product2);
        
        ProductResponse productResponse = ProductResponse.builder()
                .id(product1.getId())
                .name(product1.getName())
                .stock(product1.getStock())
                .build();
        
        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.just(franchise));
        when(branchRepository.findByFranchiseId("franchise-1")).thenReturn(Flux.just(branch));
        when(mapper.toProductResponse(any(Product.class))).thenReturn(productResponse);
        
        Mono<TopStockProductResponse> result = franchiseService.getTopStockProductsByFranchise("franchise-1");
        
        StepVerifier.create(result)
                .expectNextMatches(response -> 
                        response.getFranchiseName().equals("McDonald's") &&
                        response.getBranches().size() == 1
                )
                .verifyComplete();
    }
    
    @Test
    void getFranchiseById_Success() {
        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.just(franchise));
        when(mapper.toFranchiseResponse(franchise)).thenReturn(franchiseResponse);
        
        Mono<FranchiseResponse> result = franchiseService.getFranchiseById("franchise-1");
        
        StepVerifier.create(result)
                .expectNext(franchiseResponse)
                .verifyComplete();
    }
    
    @Test
    void getFranchiseById_NotFound() {
        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.empty());
        
        Mono<FranchiseResponse> result = franchiseService.getFranchiseById("franchise-1");
        
        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void updateFranchiseName_Success() {
        UpdateNameRequest request = UpdateNameRequest.builder().name("Burger King").build();

        FranchiseResponse updatedResponse = FranchiseResponse.builder()
                .id("franchise-1")
                .name("Burger King")
                .branchIds(new ArrayList<>())
                .build();

        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.just(franchise));
        when(franchiseRepository.save(any(Franchise.class))).thenReturn(Mono.just(franchise));
        when(mapper.toFranchiseResponse(any(Franchise.class))).thenReturn(updatedResponse);

        Mono<FranchiseResponse> result = franchiseService.updateFranchiseName("franchise-1", request);

        StepVerifier.create(result)
                .expectNextMatches(response -> response.getName().equals("Burger King"))
                .verifyComplete();

        verify(franchiseRepository, times(1)).save(any(Franchise.class));
    }

    @Test
    void updateFranchiseName_NotFound() {
        UpdateNameRequest request = UpdateNameRequest.builder().name("Burger King").build();

        when(franchiseRepository.findById("franchise-1")).thenReturn(Mono.empty());

        Mono<FranchiseResponse> result = franchiseService.updateFranchiseName("franchise-1", request);

        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}
