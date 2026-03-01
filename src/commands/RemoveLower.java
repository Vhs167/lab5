package commands;

import creators.HumanBeingCreator;
import exceptions.MustBeNotEmptyException;
import managers.CollectionManager;
import managers.InputManager;

/**
 * Команда 'remove_lower' удаляет все элементы коллекции, не превыщающие заданное значение поля impactSpeed
 */

public class RemoveLower extends AbstractCommand{

    private final CollectionManager collectionManager;
    public RemoveLower(CollectionManager collectionManager){
        super("remove_lower {element}","удалить из коллекции все элементы, меньшие, чем заданный");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) throws MustBeNotEmptyException {
        if(args.length == 0){
            throw new MustBeNotEmptyException("не может быть null");
        }
        double impactSpeed;
        try {
            impactSpeed = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Некорректное значение impactSpeed");
            return;
        }

        int removed = collectionManager.removeLower(impactSpeed);
        System.out.println("Удалено объектов: " + removed);

    }
}

