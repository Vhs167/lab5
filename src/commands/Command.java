package commands;

/**
 * Интерфейс Command является базовым контрактом поведения для всех команд
 */

public interface Command {
    String getName();
    String getDescription();
    void execute(String[] args) throws Exception;
}
