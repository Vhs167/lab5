package commands;

import Utils.DateUtils;
import managers.CollectionManager;
import managers.IOManager;

/**
 * Команда 'info' выводит информацию о коллекции
 */

public class Info extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public Info(CollectionManager collectionManager, IOManager ioManager){
        super("info","вывести в стандартный поток вывода информацию о коллекции (тип, дата инициализации, количество элементов и т.д.)");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length !=0){
            ioManager.println("команда clear не принимает аргументов!");
            return;
        }

        ioManager.println("Тип коллекции: " + collectionManager.getCollectionType());
        DateUtils.printeDate();
        ioManager.println("Количество элементов: " + collectionManager.getSize());
    }
}
