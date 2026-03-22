package lab5.commands;

import lab5.common.dto.Request;
import lab5.common.utils.Validator;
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
        String fileName = Validator.getCollectionFile();
        return csvSaver.save(fileName);
    }
}
