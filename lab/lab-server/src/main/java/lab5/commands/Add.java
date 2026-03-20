package lab5.commands;

import lab5.readers.HumanBeingInputReader;
import lab5.common.dto.CollectionResponse;
import lab5.common.dto.HumanBeingRequest;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.managers.IOManager;
import lab5.common.models.HumanBeing;

/**
 * Команда "add". Добавляет новый элемент в коллекцию.
 */

public class Add extends AbstractCommand {
    private final CollectionManager collectionManager;
    private final HumanBeingInputReader reader;


    public Add(CollectionManager collectionManager, IOManager ioManager) {
        super("add", "добавить новый элемент в коллекцию");
        this.collectionManager = collectionManager;
        reader = new HumanBeingInputReader(ioManager);
    }


    @Override
    public CollectionResponse execute(String[] args)   {
        if(args.length != 0){
            throw new IllegalArgumentException("Команда 'add' не принимает аргументов в строке");
        }
        HumanBeingRequest request = reader.read();
        HumanBeing human = HumanBeingFactory.create(request);
        return collectionManager.add(human);
    }
}
