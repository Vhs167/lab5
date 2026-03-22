package lab5.commands;


import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.utils.Validator;
import lab5.managers.CollectionManager;


/**
 * Команда 'remove_greater' удаляет все элементы коллекции, превыщающие заданное значение поля impactSpeed
 */

public class RemoveGreater extends AbstractCommand{

    private final CollectionManager collectionManager;

    public RemoveGreater(CollectionManager collectionManager){
        super("remove_greater {element}","удалить из коллекции все элементы, превышающие заданный");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request)  {
        double impactSpeed = Validator.validateDoubleArg(request.getArgs(), getName());
        return  collectionManager.removeGreater(impactSpeed);
    }
}
