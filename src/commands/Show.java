package commands;

import dto.CollectionResponse;
import managers.CollectionManager;
import managers.IOManager;
import models.HumanBeing;

/**
 * Команда 'show' выводит все элементы коллекции
 */


public class Show extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public Show(CollectionManager collectionManager, IOManager ioManager){
        super("show","вывести в стандартный поток вывода все элементы коллекции в строковом представлении");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length !=0){
            ioManager.println("команда show не принимает аргументов!");
        }
        if(collectionManager.isEmpty()){
            ioManager.println("Коллекция пуста!");
        }
        CollectionResponse response = collectionManager.getAll();
        ioManager.println(response.getMessage());
        for(HumanBeing h : response.getCollection()){
            ioManager.println(h);
        }
    }
}
