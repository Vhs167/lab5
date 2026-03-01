package commands;

import managers.CollectionManager;

/**
 * Команда 'show' выводит все элементы коллекции
 */


public class Show extends AbstractCommand{

    private final CollectionManager collectionManager;

    public Show(CollectionManager collectionManager){
        super("show","вывести в стандартный поток вывода все элементы коллекции в строковом представлении");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length !=0){
            System.out.println("команда show не принимает аргументов!");
        }
        if(collectionManager.isEmpty()){
            System.out.println("Коллекция пуста!");
        }
        collectionManager.show();
    }
}
