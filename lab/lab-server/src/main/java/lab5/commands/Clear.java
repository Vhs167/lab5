package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CollectionManager;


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
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length !=0){
            throw new IllegalArgumentException("команда clear не принимает аргументов!");
        }
        return collectionManager.clear();
    }
}
