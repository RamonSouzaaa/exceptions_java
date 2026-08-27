package br.com.exception_personalizada.controle_idade;

public class InvalidAgeException extends RuntimeException {
    
    public InvalidAgeException() {
        super();
    }
    
    public InvalidAgeException(String message) {
        super(message);
    }
}
