package com.accenture.franchise.domain.exception;

/**
 * Excepción lanzada cuando no se encuentra un recurso
 */
public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String resourceName, String resourceId) {
        super(String.format("%s con ID '%s' no encontrado", resourceName, resourceId));
    }
}
