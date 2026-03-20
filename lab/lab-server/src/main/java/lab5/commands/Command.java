package lab5.commands;

import lab5.common.dto.CollectionResponse;

/**
 * Интерфейс Command является базовым контрактом поведения для всех команд
 */

public interface Command {
    String getName();
    String getDescription();
    CollectionResponse execute(String[] args);
}
