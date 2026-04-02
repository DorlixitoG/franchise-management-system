package com.accenture.franchise.controller;

import com.accenture.franchise.application.dto.*;
import com.accenture.franchise.application.service.FranchiseService;
import com.accenture.franchise.infrastructure.web.FranchiseController;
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

import java.util.ArrayList;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@WebFluxTest(controllers = FranchiseController.class,
        excludeAutoConfiguration = {
                MongoReactiveAutoConfiguration.class,
                MongoReactiveDataAutoConfiguration.class,
                MongoReactiveRepositoriesAutoConfiguration.class
        })
@Import(GlobalExceptionHandler.class)
class FranchiseControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockBean
    private FranchiseService franchiseService;

    @Test
    void createFranchise_Success() {
        FranchiseResponse response = FranchiseResponse.builder()
                .id("franchise-1")
                .name("McDonald's")
                .branchIds(new ArrayList<>())
                .build();

        when(franchiseService.createFranchise(any(CreateFranchiseRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"McDonald's\"}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("franchise-1")
                .jsonPath("$.name").isEqualTo("McDonald's");
    }

    @Test
    void createFranchise_ValidationError() {
        webTestClient.post()
                .uri("/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"\"}")
                .exchange()
                .expectStatus().isBadRequest();
    }

    @Test
    void addBranchToFranchise_Success() {
        BranchResponse response = BranchResponse.builder()
                .id("branch-1")
                .name("Sucursal Centro")
                .franchiseId("franchise-1")
                .products(new ArrayList<>())
                .build();

        when(franchiseService.addBranchToFranchise(anyString(), any(CreateBranchRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/franchises/franchise-1/branches")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"Sucursal Centro\"}")
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("branch-1")
                .jsonPath("$.name").isEqualTo("Sucursal Centro");
    }

    @Test
    void getTopStockProducts_Success() {
        TopStockProductResponse response = TopStockProductResponse.builder()
                .franchiseName("McDonald's")
                .branches(new ArrayList<>())
                .build();

        when(franchiseService.getTopStockProductsByFranchise(anyString()))
                .thenReturn(Mono.just(response));

        webTestClient.get()
                .uri("/franchises/franchise-1/top-stock-products")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.franchiseName").isEqualTo("McDonald's");
    }

    @Test
    void updateFranchiseName_Success() {
        FranchiseResponse response = FranchiseResponse.builder()
                .id("franchise-1")
                .name("Burger King")
                .branchIds(new ArrayList<>())
                .build();

        when(franchiseService.updateFranchiseName(anyString(), any(UpdateNameRequest.class)))
                .thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/franchises/franchise-1/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"Burger King\"}")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.name").isEqualTo("Burger King");
    }

    @Test
    void updateFranchiseName_ValidationError() {
        webTestClient.patch()
                .uri("/franchises/franchise-1/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("{\"name\":\"\"}")
                .exchange()
                .expectStatus().isBadRequest();
    }
}