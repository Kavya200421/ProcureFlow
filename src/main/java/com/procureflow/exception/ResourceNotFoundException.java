package com.procureflow.exception;

// A custom, meaningful exception instead of throwing a generic RuntimeException.
// When a Supplier or PurchaseOrder isn't found by id, we throw this,
// and GlobalExceptionHandler turns it into a clean 404 response.
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
