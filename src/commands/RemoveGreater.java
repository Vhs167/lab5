package commands;

import creators.HumanBeingCreator;
import exceptions.MustBeNotEmptyException;
import managers.CollectionManager;
import managers.InputManager;
import models.HumanBeing;

/**
 * Команда 'remove_greater' удаляет все элементы коллекции, превыщающие заданное значение поля impactSpeed
 */

public class RemoveGreater extends AbstractCommand{

    private final CollectionManager collectionManager;

    public RemoveGreater(CollectionManager collectionManager){
        super("remove_greater {element}","удалить из коллекции все элементы, превышающие заданный");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) throws Exception {

        if(args.length == 0){
            throw new MustBeNotEmptyException("не может быть пустой");
        }
        double impactSpeed;
        try{
            impactSpeed = Double.parseDouble(args[0]);
        }catch(NumberFormatException e){
            System.out.println("Некорректное значение impactSpeed");
            return;
        }
        int removed = collectionManager.removeGreater(impactSpeed);
        System.out.println("Удалено объектов: " + removed);

    }
}
