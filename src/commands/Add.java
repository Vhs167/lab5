package commands;

import managers.CollectionManager;
import managers.InputManager;
import models.HumanBeing;
import creators.HumanBeingCreator;

/**
 * Команда "add". Добавляет новый элемент в коллекцию.
 */

public class Add extends AbstractCommand {
    private final CollectionManager collectionManager;
    private final HumanBeingCreator creator;

    public Add(CollectionManager collectionManager, InputManager inputManager) {
        super("add", "добавить новый элемент в коллекцию");
        this.collectionManager = collectionManager;
        this.creator = new HumanBeingCreator(inputManager);
    }


    @Override
    public void execute(String[] args)  {
        if(args.length != 0){
            System.out.println("Команда 'add' не принимает аргументов в строке");
        }
        try {
            HumanBeing human = creator.create();
            collectionManager.add(human);
            System.out.println("Элемент успешно добавлен: " + human);

        } catch (Exception e) {
            System.out.println("Ошибка при добавлении элемента: " + e.getMessage());
        }
    }
}
