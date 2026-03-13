package commands;

import dto.CollectionResponse;
import dto.HumanBeingRequest;
import exceptions.MustBeNotEmptyException;
import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;

import java.util.Iterator;

/**
 * Команда 'remove_lower' удаляет все элементы коллекции, не превыщающие заданное значение поля impactSpeed
 */

public class RemoveLower extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public RemoveLower(CollectionManager collectionManager, IOManager ioManager){
        super("remove_lower {element}","удалить из коллекции все элементы, меньшие, чем заданный");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length == 0){
            ioManager.println("не может быть пустым");
        }
        double impactSpeed;
        try {
            impactSpeed = Double.parseDouble(args[0]);
        } catch (NumberFormatException e) {
            ioManager.println("Некорректное значение impactSpeed");
            return;
        }
        CollectionResponse response = collectionManager.removeLower(impactSpeed);
        ioManager.println(response.getMessage());
    }
}

