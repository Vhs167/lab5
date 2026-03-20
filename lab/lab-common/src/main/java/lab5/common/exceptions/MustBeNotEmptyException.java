package lab5.common.exceptions;

/**
 * Исключение в случае пустого аргумента
 */

public class MustBeNotEmptyException extends RuntimeException {
    public MustBeNotEmptyException(String message) {
        super(message);
    }
}
