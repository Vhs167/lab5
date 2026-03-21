package lab5.commands;

import lab5.common.dto.CollectionResponse;
import lab5.common.dto.Request;
import lab5.managers.CollectionManager;

import java.util.Collections;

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
    public CollectionResponse execute(Request request) {
        if(request.getArgs().length != 0){
            throw new IllegalArgumentException("команда не принимает аргументов");
        }
        if(collectionManager.isEmpty()){
            throw new IllegalArgumentException("коллекция пуста!");
        }
        return new CollectionResponse(Collections.emptyList(),"Количество настоящих героев и не героев: " + collectionManager.countByRealHero());
    }
}
