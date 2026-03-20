package lab5.common.exceptions;

public class ScriptRecursionException extends RuntimeException {
    public ScriptRecursionException(String file) {
        super("Рекурсивный вызов скрипта: " + file);
    }
}
