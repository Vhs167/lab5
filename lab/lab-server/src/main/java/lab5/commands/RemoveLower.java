package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.utils.Validator;
import lab5.managers.CollectionManager;


/**
 * Команда 'remove_lower' удаляет все элементы коллекции, не превыщающие заданное значение поля impactSpeed
 */

public class RemoveLower extends AbstractCommand{

    private final CollectionManager collectionManager;


    public RemoveLower(CollectionManager collectionManager){
        super("remove_lower {element}","удалить из коллекции все элементы, меньшие, чем заданный");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        double impactSpeed = Validator.validateDoubleArg(request.getArgs(), getName());
        return collectionManager.removeLower(impactSpeed);
    }
}

