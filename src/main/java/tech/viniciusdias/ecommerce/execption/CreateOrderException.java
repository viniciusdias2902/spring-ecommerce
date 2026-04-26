package tech.viniciusdias.ecommerce.execption;

public class CreateOrderException extends RuntimeException{
    public CreateOrderException(String message) {
        super(message);
    }
}
