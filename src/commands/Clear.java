package commands;

import dto.CollectionResponse;
import managers.CollectionManager;
import managers.IOManager;

/**
 * Команда 'clear' очищает все элементы коллекции
 */

public class Clear extends AbstractCommand {

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public Clear(CollectionManager collectionManager, IOManager ioManager){
        super("clear","очистить коллекцию");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length !=0){
            ioManager.println("команда clear не принимает аргументов!");
            return;
        }
        if(collectionManager.isEmpty()){
            ioManager.println("Коллекия пуста!");
        }
        CollectionResponse response = collectionManager.clear();
        ioManager.println(response.getMessage());

    }
}
