package commands;

import dto.CollectionResponse;
import dto.HumanBeingRequest;
import exceptions.InvalidFieldException;
import factory.HumanBeingFactory;
import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;
import creators.HumanBeingInputReader;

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
    public void execute(String[] args) {
        if(args.length != 1){
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
        long id;
        try{
             id = Long.parseLong(args[0]);
            if(id <= 0){
                ioManager.println("id должен быть больше 0");
                return;
            }
        } catch (NumberFormatException e) {
            ioManager.println("id должен быть числом");
            return;

        }
        HumanBeing oldHuman = collectionManager.findById(id);

        if (oldHuman == null){
            ioManager.println("Элемент с таким id не найден");
            return;
        }
        ioManager.println("Введите новые данные: ");
        try {
            HumanBeingRequest request = humanReader.read();
            HumanBeing newHuman = HumanBeingFactory.create(request);

            CollectionResponse response = collectionManager.updateById(id, newHuman);

            ioManager.println(response.getMessage());

        }catch (InvalidFieldException e){
            ioManager.println("Ошибка: " + e.getMessage());
        }

    }
}
