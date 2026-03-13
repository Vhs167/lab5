package commands;

import managers.CollectionManager;
import managers.IOManager;

/**
 * Команда 'group_counting_by_real_hero' группирует элементы по значению поля realHero и выводит количество элементов в каждой группе
 */

public class GroupByRealHero extends AbstractCommand{

    private final CollectionManager collectionManager;
    private final IOManager ioManager;

    public GroupByRealHero(CollectionManager collectionManager, IOManager ioManager){
        super("group_counting_by_real_hero","сгруппировать элементы коллекции по значению поля realHero, вывести количество элементов в каждой группе");
        this.collectionManager = collectionManager;
        this.ioManager = ioManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 0){
            ioManager.println("команда не принимает аргументов");
        }
        if(collectionManager.isEmpty()){
            ioManager.println("коллекция пуста!");
        }
        ioManager.println("Количество настоящих героев и не героев: " + collectionManager.countByRealHero());
    }
}
