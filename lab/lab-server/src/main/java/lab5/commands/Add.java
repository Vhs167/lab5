package lab5.commands;

import lab5.common.dto.Request;
import lab5.common.dto.CollectionResponse;
import lab5.factory.HumanBeingFactory;
import lab5.managers.CollectionManager;
import lab5.common.models.HumanBeing;

/**
 * Команда "add". Добавляет новый элемент в коллекцию.
 */

public class Add extends AbstractCommand {
    private final CollectionManager collectionManager;


    public Add(CollectionManager collectionManager) {
        super("add", "добавить новый элемент в коллекцию");
        this.collectionManager = collectionManager;
    }


    @Override
    public CollectionResponse execute(Request request)   {
        if(request.getArgs().length != 0){
            throw new IllegalArgumentException("Команда 'add' требует HumanBeingRequest");
        }
        HumanBeing human = HumanBeingFactory.create(request.getHumanBeingRequest());
        return collectionManager.add(human);
    }
}
