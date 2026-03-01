package exceptions;

/**
 * Исключение в случае пустого аргумента
 */

public class MustBeNotEmptyException extends Exception {
    public MustBeNotEmptyException(String message) {
        super(message);
    }
}
