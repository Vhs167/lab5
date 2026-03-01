package commands;


import exceptions.InvalidFieldException;
import managers.CollectionManager;

/**
 * Команда 'remove_by_id' удаляет элемент из коллекции по значению его id
 */

public class RemoveById extends AbstractCommand{

    private final CollectionManager collectionManager;

    public RemoveById(CollectionManager collectionManager){
        super("remove_by_id id","удалить элемент из коллекции по его id");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) throws Exception {

        if(args.length != 1) {
            throw new InvalidFieldException("Неверное количесто аргументов");
        }
        try{
            long id = Long.parseLong(args[0]);

            if(id <=0){
                System.out.println("id должен быть больше 0");
                return;
            }
            collectionManager.removeById(id);
        } catch(NumberFormatException exception){
            System.out.println("id должен быть числом");
        }

    }
}
