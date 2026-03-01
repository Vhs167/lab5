package exceptions;

/**
 * Исключение в случае неправильного заполнения поля
 */

public class InvalidFieldException extends Exception {
    public InvalidFieldException(String message) {
        super(message);
    }
}
