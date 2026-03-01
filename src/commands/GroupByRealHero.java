package commands;

import managers.CollectionManager;

/**
 * Команда 'group_counting_by_real_hero' группирует элементы по значению поля realHero и выводит количество элементов в каждой группе
 */

public class GroupByRealHero extends AbstractCommand{

    private final CollectionManager collectionManager;

    public GroupByRealHero(CollectionManager collectionManager){
        super("group_counting_by_real_hero","сгруппировать элементы коллекции по значению поля realHero, вывести количество элементов в каждой группе");
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if(args.length != 0){
            System.out.println("команда не принимает аргументов");
        }
        if(collectionManager.isEmpty()){
            System.out.println("коллекция пуста!");
        }
        collectionManager.groupCountingByRealHero();
    }
}
