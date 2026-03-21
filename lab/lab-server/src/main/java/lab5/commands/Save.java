package lab5.commands;

import lab5.common.dto.Request;
import lab5.utils.CsvSaver;
import lab5.common.dto.CollectionResponse;


/**
 * Команда 'save' сохраняет коллекцию в файл формата csv
 */

public class Save extends AbstractCommand{

    private final CsvSaver csvSaver;

    public Save(CsvSaver csvSaver){
        super("save","сохранить коллекцию в файл");
        this.csvSaver = csvSaver;
    }

    @Override
    public CollectionResponse execute(Request request) {
        if (request.getArgs() != null && request.getArgs().length > 0) {
            throw new IllegalArgumentException("Команда save не принимает аргументы.");
        }
        String fileName = System.getenv("COLLECTION_FILE");
        if (fileName == null) {
            throw new IllegalArgumentException("Имя файла не задано в переменной окружения FILE");
        }
        return csvSaver.save(fileName);
    }
}
