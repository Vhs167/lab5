package lab5.commands;


import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.utils.Validator;
import lab5.managers.CollectionManager;


/**
 * Команда 'remove_by_id' удаляет элемент из коллекции по значению его id
 */

public class RemoveById extends AbstractCommand{

    private final CollectionManager collectionManager;


    public RemoveById(CollectionManager collectionManager){
        super("remove_by_id id","удалить элемент из коллекции по его id");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request)  {

        long id = Validator.validateLongArg(request.getArgs(), getName());
        Validator.validateId(id);
        return collectionManager.removeById(id);
    }
}
