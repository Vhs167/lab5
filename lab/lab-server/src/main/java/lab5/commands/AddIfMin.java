package lab5.commands;

import lab5.readers.HumanBeingInputReader;
import lab5.common.dto.CollectionResponse;
import lab5.common.dto.HumanBeingRequest;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.managers.IOManager;
import lab5.common.models.HumanBeing;

/**
 * Команда 'add_if_min". Добавляет элемент в коллекцию, если его ImpactSpeed минимальный
 * @author mikhail
 */


public class AddIfMin extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final HumanBeingInputReader reader;

    public AddIfMin(CollectionManager collectionManager, IOManager ioManager) {
        super("add_if_min {element}", "добавить новый элемент в коллекцию, если его значение меньше, чем у наименьшего элемента этой коллекции");
        this.collectionManager = collectionManager;
        this.reader = new HumanBeingInputReader(ioManager);
    }

    @Override
    public CollectionResponse execute(String[] args) {
        if (args.length > 0) {
            throw new IllegalArgumentException("Команда не принимает аргументы");
        }
        HumanBeingRequest request = reader.read();
        HumanBeing human = HumanBeingFactory.create(request);
        return collectionManager.addIfMin(human);

    }
}
