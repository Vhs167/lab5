package commands;

import Utils.CsvSaver;
import managers.IOManager;

/**
 * Команда 'save' сохраняет коллекцию в файл формата csv
 */

public class Save extends AbstractCommand{

    private final IOManager ioManager;
    private final CsvSaver csvSaver;

    public Save(CsvSaver csvSaver,IOManager ioManager){
        super("save","сохранить коллекцию в файл");
        this.ioManager = ioManager;
        this.csvSaver = csvSaver;
    }

    @Override
    public void execute(String[] args) {
        if (args != null && args.length > 0) {
            ioManager.println("Команда save не принимает аргументы.");
        }
        String fileName = System.getenv("COLLECTION_FILE");
        if (fileName == null) {
            ioManager.println("Имя файла не задано в переменной окружения FILE");
            return;
        }
        csvSaver.save(fileName);
    }
}
