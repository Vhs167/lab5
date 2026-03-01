package commands;

import managers.CollectionManager;
import managers.InputManager;
import models.HumanBeing;
import creators.HumanBeingCreator;

/**
 * Команда 'update' обновляет элемент коллекции по заданному id
 */

public class UpdateId extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final HumanBeingCreator humanCreator;

    public UpdateId(CollectionManager collectionManager, InputManager inputManager){
        super("update id {element}","обновить значение элемента коллекции, id которого равен заданному");
        this.collectionManager = collectionManager;
        this.humanCreator = new HumanBeingCreator(inputManager);
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 1){
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
        if(collectionManager.isEmpty()){
            throw new IllegalStateException("Коллекция пуста!");
        }
        long id;
        try{
             id = Long.parseLong(args[0]);
            if(id <= 0){
                System.out.println("id должен быть больше 0");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("id должен быть числом");
            return;

        }
        if (collectionManager.findById(id) == null){
            System.out.println("Элемент с таким id не найден");
            return;
        }
        System.out.println("Введите новые данные: ");

        HumanBeing newHuman = humanCreator.create();

        boolean updated = collectionManager.updateId(id, newHuman);

        if (updated) {
            System.out.println("Элемент успешно обновлён");
        } else {
            System.out.println("Ошибка обновления");
        }

    }
}
