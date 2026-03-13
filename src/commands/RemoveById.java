package commands;


import dto.CollectionResponse;
import exceptions.InvalidFieldException;
import managers.CollectionManager;
import managers.IOManager;


/**
 * Команда 'remove_by_id' удаляет элемент из коллекции по значению его id
 */

public class RemoveById extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public RemoveById(CollectionManager collectionManager, IOManager ioManager){
        super("remove_by_id id","удалить элемент из коллекции по его id");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args)  {

        if(args.length != 1) {
            ioManager.println("Неверное количесто аргументов");
        }
        try {
            long id = Long.parseLong(args[0]);

            if (id <= 0) {
                ioManager.println("id должен быть больше 0");
                return;
            }
            CollectionResponse response = collectionManager.removeById(id);
            ioManager.println(response.getMessage());
        } catch (Exception e) {
            ioManager.printError(e.getMessage());
        }
    }
}
