package com.accenture.franchise.service;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.BranchService;
import com.accenture.franchise.application.service.DtoMapper;
import com.accenture.franchise.domain.exception.ResourceNotFoundException;
import com.accenture.franchise.domain.model.Branch;
import com.accenture.franchise.domain.model.Product;
import com.accenture.franchise.domain.repository.BranchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Tests unitarios para BranchService
 */
@ExtendWith(MockitoExtension.class)
class BranchServiceTest {
    
    @Mock
    private BranchRepository branchRepository;
    
    @Mock
    private DtoMapper mapper;
    
    @InjectMocks
    private BranchService branchService;
    
    private Branch branch;
    private Product product;
    private CreateProductRequest createProductRequest;
    private UpdateStockRequest updateStockRequest;
    private ProductResponse productResponse;
    
    @BeforeEach
    void setUp() {
        branch = new Branch("Sucursal Centro", "franchise-1");
        branch.setId("branch-1");
        
        product = new Product("Hamburguesa", 50);
        product.setId("product-1");
        
        createProductRequest = CreateProductRequest.builder()
                .name("Hamburguesa")
                .stock(50)
                .build();
        
        updateStockRequest = UpdateStockRequest.builder()
                .stock(100)
                .build();
        
        productResponse = ProductResponse.builder()
                .id("product-1")
                .name("Hamburguesa")
                .stock(50)
                .build();
    }
    
    @Test
    void addProductToBranch_Success() {
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(mapper.toProduct(createProductRequest)).thenReturn(product);
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        when(mapper.toProductResponse(product)).thenReturn(productResponse);
        
        Mono<ProductResponse> result = branchService.addProductToBranch("branch-1", createProductRequest);
        
        StepVerifier.create(result)
                .expectNext(productResponse)
                .verifyComplete();
        
        verify(branchRepository, times(1)).save(any(Branch.class));
    }
    
    @Test
    void addProductToBranch_BranchNotFound() {
        when(branchRepository.findById("branch-1")).thenReturn(Mono.empty());
        
        Mono<ProductResponse> result = branchService.addProductToBranch("branch-1", createProductRequest);
        
        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
    
    @Test
    void removeProductFromBranch_Success() {
        branch.addProduct(product);
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        
        Mono<Void> result = branchService.removeProductFromBranch("branch-1", "product-1");
        
        StepVerifier.create(result)
                .verifyComplete();
        
        verify(branchRepository, times(1)).save(any(Branch.class));
    }
    
    @Test
    void removeProductFromBranch_ProductNotFound() {
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        
        Mono<Void> result = branchService.removeProductFromBranch("branch-1", "product-1");
        
        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
    
    @Test
    void updateProductStock_Success() {
        branch.addProduct(product);
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        when(mapper.toProductResponse(any(Product.class))).thenReturn(productResponse);
        
        Mono<ProductResponse> result = branchService.updateProductStock("branch-1", "product-1", updateStockRequest);
        
        StepVerifier.create(result)
                .expectNext(productResponse)
                .verifyComplete();
        
        verify(branchRepository, times(1)).save(any(Branch.class));
    }
    
    @Test
    void updateProductStock_ProductNotFound() {
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        
        Mono<ProductResponse> result = branchService.updateProductStock("branch-1", "product-1", updateStockRequest);
        
        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
    
    @Test
    void getBranchById_Success() {
        BranchResponse branchResponse = BranchResponse.builder()
                .id("branch-1")
                .name("Sucursal Centro")
                .franchiseId("franchise-1")
                .build();
        
        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(mapper.toBranchResponse(branch)).thenReturn(branchResponse);
        
        Mono<BranchResponse> result = branchService.getBranchById("branch-1");
        
        StepVerifier.create(result)
                .expectNext(branchResponse)
                .verifyComplete();
    }

    @Test
    void updateBranchName_Success() {
        UpdateNameRequest request = UpdateNameRequest.builder().name("Sucursal Norte").build();

        BranchResponse updatedResponse = BranchResponse.builder()
                .id("branch-1")
                .name("Sucursal Norte")
                .franchiseId("franchise-1")
                .build();

        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        when(mapper.toBranchResponse(any(Branch.class))).thenReturn(updatedResponse);

        Mono<BranchResponse> result = branchService.updateBranchName("branch-1", request);

        StepVerifier.create(result)
                .expectNextMatches(response -> response.getName().equals("Sucursal Norte"))
                .verifyComplete();

        verify(branchRepository, times(1)).save(any(Branch.class));
    }

    @Test
    void updateBranchName_NotFound() {
        UpdateNameRequest request = UpdateNameRequest.builder().name("Sucursal Norte").build();

        when(branchRepository.findById("branch-1")).thenReturn(Mono.empty());

        Mono<BranchResponse> result = branchService.updateBranchName("branch-1", request);

        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }

    @Test
    void updateProductName_Success() {
        branch.addProduct(product);
        UpdateNameRequest request = UpdateNameRequest.builder().name("Big Mac").build();

        ProductResponse updatedResponse = ProductResponse.builder()
                .id("product-1")
                .name("Big Mac")
                .stock(50)
                .build();

        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));
        when(branchRepository.save(any(Branch.class))).thenReturn(Mono.just(branch));
        when(mapper.toProductResponse(any(Product.class))).thenReturn(updatedResponse);

        Mono<ProductResponse> result = branchService.updateProductName("branch-1", "product-1", request);

        StepVerifier.create(result)
                .expectNextMatches(response -> response.getName().equals("Big Mac"))
                .verifyComplete();

        verify(branchRepository, times(1)).save(any(Branch.class));
    }

    @Test
    void updateProductName_ProductNotFound() {
        UpdateNameRequest request = UpdateNameRequest.builder().name("Big Mac").build();

        when(branchRepository.findById("branch-1")).thenReturn(Mono.just(branch));

        Mono<ProductResponse> result = branchService.updateProductName("branch-1", "product-1", request);

        StepVerifier.create(result)
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}
