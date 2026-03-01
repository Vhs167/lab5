package commands;

import creators.HumanBeingCreator;
import exceptions.MustBeNotEmptyException;
import managers.CollectionManager;
import managers.InputManager;
import models.HumanBeing;

/**
 * Команда 'add_if_min". Добавляет элемент в коллекцию, если его ImpactSpeed минимальный
 * @author mikhail
 */


public class AddIfMin extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final HumanBeingCreator creator;

    public AddIfMin(CollectionManager collectionManager, InputManager inputManager) {
        super("add_if_min {element}", "добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции");
        this.collectionManager = collectionManager;
        this.creator = new HumanBeingCreator(inputManager);
    }

    @Override
    public void execute(String[] args) throws Exception{
        HumanBeing human = creator.create();
        if(human == null){
            throw new MustBeNotEmptyException("не может быть null");
        }

        boolean added = collectionManager.addIfMin(human);
        if(added){
            System.out.println("Новый элемент успешно добавлен");
        }
        else{
            System.out.println("Элемент не добавлен, impactSpeed не минимален");
        }
    }
}
