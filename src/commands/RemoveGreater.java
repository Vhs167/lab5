package commands;


import managers.CollectionManager;
import managers.IOManager;

/**
 * Команда 'remove_greater' удаляет все элементы коллекции, превыщающие заданное значение поля impactSpeed
 */

public class RemoveGreater extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public RemoveGreater(CollectionManager collectionManager, IOManager ioManager){
        super("remove_greater {element}","удалить из коллекции все элементы, превышающие заданный");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args)  {

        if(args.length == 0){
            ioManager.println("не может быть пустой");
        }
        double impactSpeed;
        try{
            impactSpeed = Double.parseDouble(args[0]);
        }catch(NumberFormatException e){
            ioManager.println("Некорректное значение impactSpeed");
            return;
        }

        ioManager.println("Удалено объектов: " + collectionManager.removeGreater(impactSpeed));

    }
}
