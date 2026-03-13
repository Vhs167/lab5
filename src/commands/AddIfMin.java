package commands;

import creators.HumanBeingInputReader;
import dto.CollectionResponse;
import dto.HumanBeingRequest;
import exceptions.InvalidFieldException;
import factory.HumanBeingFactory;
import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;

/**
 * Команда 'add_if_min". Добавляет элемент в коллекцию, если его ImpactSpeed минимальный
 * @author mikhail
 */


public class AddIfMin extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final HumanBeingInputReader reader;
    private final IOManager ioManager;

    public AddIfMin(CollectionManager collectionManager, IOManager ioManager) {
        super("add_if_min {element}", "добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
        this.reader = new HumanBeingInputReader(ioManager);
    }

    @Override
    public void execute(String[] args) {
        if (args.length > 0) {
            throw new IllegalArgumentException("Команда не принимает аргументы");
        }
        try {
            HumanBeingRequest request = reader.read();
            HumanBeing human = HumanBeingFactory.create(request);


            HumanBeing minHuman = collectionManager.getMinImpactSpeed();

            if (minHuman == null || human.getImpactSpeed() < minHuman.getImpactSpeed()) {
                CollectionResponse response = collectionManager.add(human);
                ioManager.println(response.getMessage());
            } else {
                ioManager.println("Элемент не добавлен, impactSpeed не минимален");

            }
        }catch (InvalidFieldException e){
            System.out.println(e.getMessage());
        }
    }
}
