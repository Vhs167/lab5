package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.common.utils.Validator;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.common.models.HumanBeing;

/**
 * Команда 'update' обновляет элемент коллекции по заданному id
 */

public class UpdateById extends AbstractCommand{

    private final CollectionManager collectionManager;

    public UpdateById(CollectionManager collectionManager){
        super("update id {element}","обновить значение элемента коллекции, id которого равен заданному");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        long id = Validator.validateLongArg(request.getArgs(), getName());
        Validator.validateId(id);

        HumanBeing oldHuman = collectionManager.findById(id);
        Validator.validateExists(oldHuman);

        HumanBeing newHuman = HumanBeingFactory.create(request.getHumanBeingRequest());
        return collectionManager.updateById(id, newHuman);
    }
}
