package lab5.commands;


import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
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

        if(request.getArgs().length != 1) {
            throw new IllegalArgumentException("Неверное количесто аргументов");
        }
        long id = Long.parseLong(request.getArgs()[0]);

        if (id <= 0) {
            throw new IllegalArgumentException("id должен быть больше 0");
        }
        return collectionManager.removeById(id);
    }
}
