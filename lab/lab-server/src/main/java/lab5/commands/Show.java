package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.utils.Validator;
import lab5.managers.CollectionManager;


/**
 * Команда 'show' выводит все элементы коллекции
 */


public class Show extends AbstractCommand{

    private final CollectionManager collectionManager;

    public Show(CollectionManager collectionManager){
        super("show","вывести в стандартный поток вывода все элементы коллекции в строковом представлении");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        Validator.validateIsEmpty(collectionManager.getCollection());
        return collectionManager.getAll();
    }
}
