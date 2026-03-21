package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;

/**
 * Интерфейс Command является базовым контрактом поведения для всех команд
 */

public interface Command {
    String getName();
    String getDescription();
    CollectionResponse execute(Request request);
}
