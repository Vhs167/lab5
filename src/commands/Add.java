package commands;

import creators.HumanBeingInputReader;
import dto.CollectionResponse;
import dto.HumanBeingRequest;
import factory.HumanBeingFactory;
import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;

/**
 * Команда "add". Добавляет новый элемент в коллекцию.
 */

public class Add extends AbstractCommand {
    private final CollectionManager collectionManager;
    private final IOManager ioManager;
    private final HumanBeingInputReader reader;


    public Add(CollectionManager collectionManager, IOManager ioManager) {
        super("add", "добавить новый элемент в коллекцию");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
        reader = new HumanBeingInputReader(ioManager);
    }


    @Override
    public void execute(String[] args)  {
        if(args.length != 0){
            ioManager.println("Команда 'add' не принимает аргументов в строке");
            return;
        }
            try {
                HumanBeingRequest request = reader.read();
                HumanBeing human = HumanBeingFactory.create(request);
                CollectionResponse response = collectionManager.add(human);
                ioManager.println(response.getMessage());

            } catch (Exception e) {
                ioManager.printError("Ошибка при добавлении элемента: " + e.getMessage());
            }
    }
}
