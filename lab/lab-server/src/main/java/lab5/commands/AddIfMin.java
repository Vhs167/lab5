package lab5.commands;

import lab5.common.dto.Request;
import lab5.common.dto.CollectionResponse;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.common.models.HumanBeing;

/**
 * Команда 'add_if_min". Добавляет элемент в коллекцию, если его ImpactSpeed минимальный
 * @author mikhail
 */


public class AddIfMin extends AbstractCommand{

    private final CollectionManager collectionManager;

    public AddIfMin(CollectionManager collectionManager) {
        super("add_if_min {element}", "добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции");
        this.collectionManager = collectionManager;
    }

    @Override
    public CollectionResponse execute(Request request) {
        if (request.getArgs().length > 0) {
            throw new IllegalArgumentException("Команда не принимает аргументы");
        }
        HumanBeing human = HumanBeingFactory.create(request.getHumanBeingRequest());
        return collectionManager.addIfMin(human);

    }
}
