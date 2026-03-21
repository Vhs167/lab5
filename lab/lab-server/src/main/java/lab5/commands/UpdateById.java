package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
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
        if(request.getArgs().length != 1){
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
        long id;
             id = Long.parseLong(request.getArgs()[0]);
            if(id <= 0) {
                throw new IllegalArgumentException("id должен быть больше 0");
            }
        HumanBeing oldHuman = collectionManager.findById(id);

        if (oldHuman == null){
            throw new IllegalStateException("Элемент с таким id не найден");
        }
            HumanBeing newHuman = HumanBeingFactory.create(request.getHumanBeingRequest());

            return collectionManager.updateById(id, newHuman);
    }
}
