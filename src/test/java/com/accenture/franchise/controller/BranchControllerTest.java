package com.accenture.franchise.controller;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.BranchService;
import com.accenture.franchise.infrastructure.web.BranchController;
import com.accenture.franchise.infrastructure.web.GlobalExceptionHandler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.data.mongo.MongoReactiveDataAutoConfiguration;
import org.springframework.boot.autoconfigure.data.mongo.MongoReactiveRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoReactiveAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@WebFluxTest(controllers = BranchController.class,
        excludeAutoConfiguration = {
                MongoReactiveAutoConfiguration.class,
                MongoReactiveDataAutoConfiguration.class,
                MongoReactiveRepositoriesAutoConfiguration.class
        })
@Import(GlobalExceptionHandler.class)
class BranchControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private BranchService branchService;

    @Test
    void addProductToBranch_Success() {
        ProductResponse response = ProductResponse.builder()
                .id("product-1")
                .name("Hamburguesa")
                .stock(50)
                .build();

        when(branchService.addProductToBranch(anyString(), any(CreateProductRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/branches/branch-1/products")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"Hamburguesa\",\"stock\":50}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("product-1")
                .jsonPath("$.name").isEqualTo("Hamburguesa")
                .jsonPath("$.stock").isEqualTo(50);
    }

    @Test
    void addProductToBranch_ValidationError() {
        webTestClient.post()
                .uri("/branches/branch-1/products")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"\",\"stock\":-1}")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void removeProductFromBranch_Success() {
        when(branchService.removeProductFromBranch(anyString(), anyString()))
                .thenReturn(Mono.empty());

        webTestClient.delete()
                .uri("/branches/branch-1/products/product-1")
                .exchange()
                .expectStatus().isNoContent();
    }

    @Test
    void updateProductStock_Success() {
        ProductResponse response = ProductResponse.builder()
                .id("product-1")
                .name("Hamburguesa")
                .stock(100)
                .build();

        when(branchService.updateProductStock(anyString(), anyString(), any(UpdateStockRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/branches/branch-1/products/product-1/stock")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"stock\":100}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.stock").isEqualTo(100);
    }

    @Test
    void updateBranchName_Success() {
        BranchResponse response = BranchResponse.builder()
                .id("branch-1")
                .name("Sucursal Norte")
                .franchiseId("franchise-1")
                .build();

        when(branchService.updateBranchName(anyString(), any(UpdateNameRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/branches/branch-1/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"Sucursal Norte\"}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Sucursal Norte");
    }

    @Test
    void updateProductName_Success() {
        ProductResponse response = ProductResponse.builder()
                .id("product-1")
                .name("Big Mac")
                .stock(50)
                .build();

        when(branchService.updateProductName(anyString(), anyString(), any(UpdateNameRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/branches/branch-1/products/product-1/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"Big Mac\"}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Big Mac");
    }
}