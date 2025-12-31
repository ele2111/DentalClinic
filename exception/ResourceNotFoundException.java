// src/main/java/com/dentalclinic/exception/ResourceNotFoundException.java
package com.dentalclinic.exception;

public class ResourceNotFoundException extends RuntimeException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}