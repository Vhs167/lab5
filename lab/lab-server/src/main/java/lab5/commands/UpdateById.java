package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.HumanBeingRequest;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.managers.IOManager;
import lab5.common.models.HumanBeing;
import lab5.readers.HumanBeingInputReader;

/**
 * Команда 'update' обновляет элемент коллекции по заданному id
 */

public class UpdateById extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final HumanBeingInputReader humanReader;
    private final IOManager ioManager;

    public UpdateById(CollectionManager collectionManager, IOManager ioManager){
        super("update id {element}","обновить значение элемента коллекции, id которого равен заданному");
        this.collectionManager = collectionManager;
        this.humanReader = new HumanBeingInputReader(ioManager);
        this.ioManager = ioManager;
    }

    @Override
    public CollectionResponse execute(String[] args) {
        if(args.length != 1){
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
        long id;
             id = Long.parseLong(args[0]);
            if(id <= 0) {
                throw new IllegalArgumentException("id должен быть больше 0");
            }
        HumanBeing oldHuman = collectionManager.findById(id);

        if (oldHuman == null){
            throw new IllegalStateException("Элемент с таким id не найден");
        }
        ioManager.println("Введите новые данные: ");
            HumanBeingRequest request = humanReader.read();
            HumanBeing newHuman = HumanBeingFactory.create(request);

            return collectionManager.updateById(id, newHuman);
    }
}
