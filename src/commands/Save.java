package commands;

import managers.CollectionManager;

/**
 * Команда 'save' сохраняет коллекцию в файл формата csv
 */

public class Save extends AbstractCommand{

    private final CollectionManager collectionManager;

    public Save(CollectionManager collectionManager){
        super("save","сохранить коллекцию в файл");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if (args != null && args.length > 0) {
            System.out.println("Команда save не принимает аргументы.");
        }
        String fileName = System.getenv("COLLECTION_FILE");
        if (fileName == null) {
            System.out.println("Имя файла не задано в переменной окружения FILE");
            return;
        }
        collectionManager.save(fileName);
    }
}
