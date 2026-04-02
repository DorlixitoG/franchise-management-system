package com.accenture.franchise.application.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO de respuesta para el producto con más stock por sucursal
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopStockProductResponse {
    private String franchiseName;
    private List<BranchTopProduct> branches;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BranchTopProduct {
        private String branchId;
        private String branchName;
        private ProductResponse topProduct;
    }
}
