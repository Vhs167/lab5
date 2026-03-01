package commands;

import managers.CollectionManager;

/**
 * Команда 'info' выводит информацию о коллекции
 */

public class Info extends AbstractCommand{

    private final CollectionManager collectionManager;

    public Info(CollectionManager collectionManager){
        super("info","вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        collectionManager.info();
    }
}
