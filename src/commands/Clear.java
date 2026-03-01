package commands;

import managers.CollectionManager;

/**
 * Команда 'clear' очищает все элементы коллекции
 */

public class Clear extends AbstractCommand {

    private final CollectionManager collectionManager;

    public Clear(CollectionManager collectionManager){
        super("clear","очистить коллекцию");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length !=0){
            System.out.println("команда clear не принимает аргументов!");
        }
        if(collectionManager.isEmpty()){
            System.out.println("Коллекия пуста!");
        }
        System.out.println("Коллекция очищена");
        collectionManager.clear();
    }
}
